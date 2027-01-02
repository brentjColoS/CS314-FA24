const byId = id => document.getElementById(id);
const modes = document.querySelectorAll('.modes button');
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
let active = 1;

function showTrip(index) {
  active = index;
  const { order, legs } = tours[index];
  modes.forEach((button, i) => button.setAttribute('aria-pressed', i === index));
  byId('explanation').textContent = descriptions[index];
  byId('total').textContent = totals[index].toLocaleString('en-US') + ' mi';
  byId('saving').textContent = index ? (totals[0] - totals[index]) + ' mi shorter' : 'Great-circle miles';

  let rows = '<div class="row"><i>1</i><b>Denver</b><span>—</span><span>0</span></div>';
  let lines = '', pins = '', sum = 0;
  order.forEach((city, i) => {
    const next = (i + 1) % order.length;
    const { x, y } = points[city];
    const end = points[order[next]];
    const [dx, dy] = offsets[city];
    const anchor = city === 1 ? 'end' : city === 0 || city === 5 ? 'start' : 'middle';
    sum += legs[i];
    rows += `<button class="row" data-leg="${i}">
      <i>${next ? next + 1 : '↩'}</i><b>${next ? cities[order[next]].name : 'Denver'}</b>
      <span>${legs[i]}</span><span>${sum}</span></button>`;
    lines += `<line x1="${x}" y1="${y}" x2="${end.x}" y2="${end.y}" stroke-width="5"/>`;
    pins += `<g class="pin" data-leg="${(i + order.length - 1) % order.length}"
        transform="translate(${x} ${y})">
        <circle r="19"/><text class="num" y="6">${i + 1}</text>
        <text x="${dx}" y="${dy}" text-anchor="${anchor}">${cities[city].name}</text>
      </g>`;
  });
  byId('list').innerHTML = rows;
  byId('map').innerHTML = lines + pins;
  document.querySelectorAll('[data-leg]').forEach(item => {
    item.onclick = () => highlight(Number(item.dataset.leg));
  });
  highlight(index === 0 ? 0 : 3);
}

function highlight(i) {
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
showTrip(active);
