const byId = id => document.getElementById(id);
const modes = document.querySelectorAll('.modes button');
const choices = document.querySelectorAll('.choices button');
const totals = tours.map(t => t.legs.reduce((a, b) => a + b, 0));
const descriptions = [
  'The original six stops, in the order added.',
  'The Java optimizer picks the closest unvisited stop.',
  'Demo comparison: all 120 orders with Denver fixed.'
];
const points = cities.map(city => ({
  x: 310 + (Number(city.longitude) + 106.25) * 82,
  y: 60 + (40.59 - Number(city.latitude)) * 105
}));
const offsets = [[32, 6], [-64, 6], [0, -29], [0, 41], [-44, -31], [36, 6]];
let active;

// Both alternatives share three legs to Aspen. Scale their remaining legs to the same distance.
const remaining = tours.slice(1).map(t => t.legs.slice(3).reduce((a, b) => a + b, 0));
const branches = tours.slice(1).map(({ order, legs }, i) => {
  const button = document.createElement('button');
  button.className = 'branch';
  const next = cities[order[4]].name;
  const segments = legs.slice(3).map(distance =>
    `<span style="width:${100 * distance / Math.max(...remaining)}%">${distance}</span>`).join('');
  button.innerHTML = `<b>${next} first</b><span>${totals[i + 1]} mi loop</span><span class="strip">${segments}</span>`;
  button.setAttribute('aria-label', `${next} first: ${legs[3]} mi to ${next}, ${legs[4]} to ${cities[order[5]].name}, ${legs[5]} to Denver. ${totals[i + 1]} mi loop.`);
  button.onclick = () => showTrip(i + 1, false, true);
  byId('branches').append(button);
  return button;
});

function showTrip(index, pauseAtAspen = false, fromChoice = false) {
  active = index;
  const { order, legs } = tours[index];
  const length = pauseAtAspen ? 3 : legs.length;
  const firstDrawn = fromChoice ? 3 : 0;
  const total = legs.slice(0, length).reduce((sum, leg) => sum + leg, 0);
  modes.forEach((button, i) => button.setAttribute('aria-pressed', !pauseAtAspen && i === index));
  [choices, branches].forEach(group => group.forEach((button, i) =>
    button.setAttribute('aria-pressed', !pauseAtAspen && i + 1 === index)));
  byId('save').disabled = pauseAtAspen;
  byId('direction').textContent = pauseAtAspen ? 'Denver to Aspen · 4 of 6 stops' : 'Round trip from Denver';
  byId('explanation').textContent = descriptions[index];
  byId('total').textContent = total.toLocaleString('en-US') + ' mi';
  byId('saving').textContent = pauseAtAspen ? 'So far' : index ? (totals[0] - total) + ' mi saved vs. entered' : 'As entered';
  byId('outcome').textContent = pauseAtAspen
    ? 'The planner picks the closest unvisited stop. Choose one to complete the loop back to Denver.'
    : [
      'The original order covers 1,040 mi. Replay to Aspen to try the nearest-stop rule.',
      'Pueblo saves 8 mi now but costs 118 mi overall. The 231 mi return from Durango brings the loop to 798 mi.',
      'Durango adds 8 mi now but saves 118 mi overall. Just 105 mi from Pueblo to Denver brings the loop to 680 mi.'
    ][index];

  let rows = '<div class="row"><i>1</i><b>Denver</b><span>—</span><span>0</span></div>';
  let lines = '', pins = '', sum = 0;
  order.forEach((city, i) => {
    const next = (i + 1) % order.length;
    const { x, y } = points[city];
    const end = points[order[next]];
    const [dx, dy] = offsets[city];
    const anchor = city === 1 ? 'end' : city === 0 || city === 5 ? 'start' : 'middle';
    const delay = (i - firstDrawn) * 450;
    if (i < length) {
      sum += legs[i];
      rows += `<button class="row" data-leg="${i}">
        <i>${next ? next + 1 : '↩'}</i><b>${cities[order[next]].name}</b>
        <span>${legs[i]}</span><span>${sum}</span></button>`;
      lines += `<line class="${delay >= 0 ? 'draw' : ''}" pathLength="1" style="--delay:${delay}ms"
        x1="${x}" y1="${y}" x2="${end.x}" y2="${end.y}" stroke-width="5"/>`;
    }
    const candidate = i > length;
    if (candidate) {
      const aspen = points[order[length]];
      lines += `<path d="M${aspen.x} ${aspen.y} L${x} ${y}" stroke="#ffcc83" stroke-width="3" stroke-dasharray="7 8"/>`;
    }
    const pinAction = candidate ? `data-choice="${i - length}"` :
      pauseAtAspen && i === 0 ? '' : `data-leg="${(i + order.length - 1) % order.length}"`;
    pins += `<g class="pin ${!candidate && delay > 0 ? 'arrive' : ''}" ${pinAction}
        style="--delay:${delay - 140}ms" transform="translate(${x} ${y})">
        <circle r="19"/><text class="num" y="6">${candidate ? '?' : i + 1}</text>
        <text x="${dx}" y="${dy}" text-anchor="${anchor}">${cities[city].name}</text>
      </g>`;
  });
  byId('list').innerHTML = rows;
  byId('map').innerHTML = lines + pins;
  document.querySelectorAll('[data-leg]').forEach(item => {
    item.onclick = () => highlight(Number(item.dataset.leg));
  });
  document.querySelectorAll('[data-choice]').forEach(pin => {
    pin.onclick = () => showTrip(Number(pin.dataset.choice), false, true);
  });
  highlight(pauseAtAspen ? 2 : index === 0 ? 0 : 3);
}

function highlight(i) {
  branches.forEach((button, route) => button.querySelectorAll('.strip span').forEach((segment, leg) =>
    segment.classList.toggle('inspected', active === route + 1 && i === leg + 3)));
  const { order, legs } = tours[active];
  const start = cities[order[i]];
  const end = cities[order[(i + 1) % order.length]];
  byId('leg').textContent = start.name + ' → ' + end.name + ' · ' + legs[i] + ' mi';
  document.querySelectorAll('#map line').forEach((line, j) => {
    line.setAttribute('stroke', i === j ? '#ffcc83' : '#63e9c9');
  });
  document.querySelectorAll('.pin').forEach(pin => pin.classList.toggle('on', i === Number(pin.dataset.leg)));
  document.querySelectorAll('button.row').forEach((row, j) => row.setAttribute('aria-pressed', i === j));
}

byId('save').onclick = () => {
  const places = tours[active].order.map(index => cities[index]);
  const link = document.createElement('a');
  link.download = 'Colorado loop.json';
  link.href = 'data:application/json;charset=utf-8,' + encodeURIComponent(JSON.stringify({ places }, null, 2));
  link.click();
};
modes.forEach((button, i) => button.onclick = () => showTrip(i));
choices.forEach((button, i) => button.onclick = () => showTrip(i + 1, false, true));
byId('replay').onclick = () => showTrip(1, true);
showTrip(1, true);
