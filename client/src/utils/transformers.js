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
	// Check if the type is 'lat' for latitude or 'lng' for longitude
	if (type === 'latitude') {
			if (value > 0) {
					return 'N';
			} else if (value < 0) {
					return 'S';
			}
	} else if (type === 'longitude') {
			if (value > 0) {
					return 'E';
			} else if (value < 0) {
					return 'W';
			}
	}
	// Return an empty string if value is 0 or type is invalid
	return '';
}