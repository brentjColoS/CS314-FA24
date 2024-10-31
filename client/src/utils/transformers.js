export function latLngToText(latLng, precision = 2) {
	const lat = latLng?.lat ?? latLng?.latitude;
	const lng = latLng?.lng ?? latLng?.longitude;
	let latitude = "latitude";
	let longitude = "longitude";
    return latLng && lat !== undefined && lng !== undefined ? `${lat.toFixed(precision)}°${evaluateCoordinate(lat, latitude)}, ${lng.toFixed(precision)}°${evaluateCoordinate(lng, longitude)}` : "";
}

export function placeToLatLng(place) {
    return place && place.latitude !== undefined && place.longitude !== undefined ? { lat: parseFloat(place.latitude), lng: parseFloat(place.longitude) } : place;
}

export function latLngToPlace(latLng) {
    return latLng && latLng.lat !== undefined && latLng.lng !== undefined ? { latitude: latLng.lat.toString(), longitude: latLng.lng.toString() } : latLng;
}

function evaluateCoordinate(value, type) {
	const directionMap = {
		latitude: value > 0 ? 'N' : 'S',
		longitude: value > 0 ? 'E' : 'W'
	};
	
	return value === 0 ? '' : directionMap[type] || '';
}