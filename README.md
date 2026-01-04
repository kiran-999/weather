# WeatherScope - Modern Weather Application

A beautiful, responsive weather application built with Java Spring Boot backend and modern frontend technologies.

## Features

### 🎨 Stunning Registration Page
- **Frosted Glass Effect**: Modern glassmorphism design with backdrop blur
- **High-Quality Background**: Dynamic weather-themed imagery
- **Smooth Animations**: Floating elements and slide-in effects
- **Mobile-First Design**: Fully responsive across all devices

### 🌤️ Weather Dashboard
- **Real-Time Weather Data**: Current conditions with temperature, humidity, wind
- **5-Day Forecast**: Extended weather predictions
- **Beautiful UI**: Dark theme with glass card effects
- **Quick Search**: Popular city shortcuts
- **Local Storage**: Remembers last searched city and user preferences

### 🔧 Technical Stack
- **Backend**: Java 17 + Spring Boot 3.2.0
- **Frontend**: HTML5, JavaScript, Tailwind CSS
- **Icons**: Font Awesome 6.0
- **Design**: Glassmorphism, Modern gradients
- **Storage**: Browser localStorage for user preferences

## Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Running the Application

1. **Navigate to project directory**:
   ```bash
   cd D:\weather

   ```

2. **Run with Maven**:
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**:
   - Open your browser and go to: `http://localhost:8080`
   - Start with the beautiful registration page
   - Enter any username, email, and password to proceed
   - Search for cities like "London", "New York", "Tokyo", "Mumbai"

## API Endpoints

### Weather API
- `GET /api/weather/current?city={cityName}` - Get current weather
- `GET /api/weather/forecast?city={cityName}` - Get 5-day forecast

### Web Routes
- `GET /` - Registration page (default)
- `GET /register` - Registration page
- `GET /dashboard` - Weather dashboard

## Project Structure

```
src/
├── main/
│   ├── java/com/weather/
│   │   ├── WeatherApplication.java      # Main Spring Boot application
│   │   ├── controller/
│   │   │   ├── WeatherController.java   # REST API endpoints
│   │   │   └── WebController.java       # Web page routes
│   │   ├── service/
│   │   │   └── WeatherService.java      # Weather data service
│   │   └── model/
│   │       ├── WeatherData.java         # Current weather model
│   │       └── ForecastDay.java         # Forecast day model
│   └── resources/
│       ├── templates/
│       │   ├── register.html            # Registration page
│       │   └── dashboard.html           # Weather dashboard
│       └── application.properties       # App configuration
```

## Features in Detail

### Registration Page
- **Visual Design**: Stunning background with weather imagery
- **Glassmorphism**: Modern frosted glass effect for the form
- **Animations**: Floating weather icons and smooth transitions
- **Form Validation**: Client-side validation for all fields
- **Local Storage**: Saves user data for dashboard personalization

### Weather Dashboard
- **Search Functionality**: Real-time city search with autocomplete feel
- **Current Weather**: Large temperature display with weather icons
- **Detailed Metrics**: Wind speed, humidity, feels-like temperature
- **5-Day Forecast**: Scrollable forecast cards with high/low temps
- **Quick Access**: Popular city buttons for instant weather
- **Responsive Design**: Perfect on mobile, tablet, and desktop

### Data Simulation
The application simulates real weather data with:
- Realistic temperature ranges (15-35°C)
- Various weather conditions (sunny, cloudy, rainy, etc.)
- Wind speed and direction
- Humidity levels
- Weather icons and descriptions

## Customization

### Adding Real Weather API
To integrate with a real weather service:

1. Update `WeatherService.java`
2. Add API key configuration in `application.properties`
3. Implement HTTP client for external API calls
4. Parse real API responses into existing models

### Styling Modifications
- Colors: Modify CSS custom properties in HTML templates
- Animations: Adjust keyframes and transition durations
- Layout: Update Tailwind CSS classes for different layouts

## Browser Support
- Chrome 90+
- Firefox 88+
- Safari 14+
- Edge 90+

## Performance Features
- **Lazy Loading**: Images and content load on demand
- **Caching**: Browser caching for static resources
- **Optimized Assets**: Compressed CSS and minimal JavaScript
- **Responsive Images**: Adaptive image loading

## Security Features
- **Input Validation**: Server-side validation for all inputs
- **CORS Configuration**: Proper cross-origin resource sharing
- **XSS Protection**: HTML escaping and sanitization


##🧪 Testing

- APIs can be tested using Postman or browser
- UI pages can be accessed directly via browser


📌 Future Enhancements

-Real-time weather API integration
-User authentication
-Responsive UI
-Database integration
-Deployment on cloud (AWS / Render / Railway)

##Screenshots
<img width="1917" height="819" alt="weather1" src="https://github.com/user-attachments/assets/2098162b-b622-44de-8a7a-8f4a1612c865" />
<img width="1909" height="809" alt="weather2" src="https://github.com/user-attachments/assets/01fef55b-ceb9-443b-8409-669cd3462fc0" />
<img width="1894" height="827" alt="weather3" src="https://github.com/user-attachments/assets/ae416264-030c-4640-bfd3-649d6ac57c0a" />
<img width="1900" height="819" alt="weather4" src="https://github.com/user-attachments/assets/b52c423b-805b-42bf-8cd3-748cf2802c44" />
<img width="1891" height="803" alt="weather5" src="https://github.com/user-attachments/assets/ba243c40-b31c-4b30-87ce-ef0f986cd4a1" />
<img width="1889" height="808" alt="weather6" src="https://github.com/user-attachments/assets/ea825730-ce7f-42de-8152-8a5075fcf710" />
<img width="1885" height="824" alt="weather7" src="https://github.com/user-attachments/assets/3b51abce-3e58-4633-8a48-43a7da446fa9" />
<img width="1880" height="811" alt="weather8" src="https://github.com/user-attachments/assets/4b3f60c1-945a-4131-989a-39e1dcee7a13" />
<img width="1885" height="817" alt="weather9" src="https://github.com/user-attachments/assets/15f6a66f-70cf-4b0b-b2b8-34ee7cdc2323" />



---

**Built with ❤️ using modern web technologies**
