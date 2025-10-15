## Key Features

### 1. Retrieve Weather Details by Date or Month  
- **Endpoint**: `GET /api/weather`  
- **Query Parameters**:  
  - `date=YYYY-MM-DD` — returns 24 hourly records for that exact day  
  - `month=MM`          — returns every record across all years for that calendar month  
- **Returned Fields**:  
  - `timestamp` (ISO-8601)  
  - `condition` (e.g. “Clear”, “Smoke”)  
  - `temperature` (°C)  
  - `humidity` (%)  
  - `pressure` (hPa)  
- **Examples**:  
  ```bash
  curl "http://localhost:8080/api/weather?date=1996-11-01"
  curl "http://localhost:8080/api/weather?month=11"


2. Monthly Temperature Statistics for a Given Year
Endpoint: GET /api/stats/{year}

Path Parameter:

{year} — four-digit year (e.g. 1996)

Response: JSON object mapping month1…month12 to an array [min, median, max] of that month’s temperatures

Example:
curl "http://localhost:8080/api/stats/1996"

JSON:
{
  "month1":  [],
  …
  "month11": [9.0, 14.0, 30.0],
  "month12": [5.0, 9.0, 11.0]
}




