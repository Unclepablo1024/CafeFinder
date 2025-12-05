# Cafe Finder

A fullstack web application for discovering and reviewing cafes. Think Yelp, but focused on coffee shops with a community-driven approach.

**Tech Stack:** Java 17 + Spring Boot 3, MongoDB, React + Vite  
**Deployment:** Render (Backend & Frontend)

## Features

- Modern React frontend with routing and state management
- Spring Boot backend with MongoDB database
- JWT authentication system
- Comprehensive cafe and review management
- Real-time busy hours tracking
- Advanced search with filters
- Map integration (Google Maps)
- Responsive UI design

## Prerequisites

- Java 17 or higher
- Node.js 18+ and npm
- Docker and Docker Compose (for local MongoDB)
- Google Maps API key (for map features)

## Local Development Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd CafeFinder
```

### 2. Set Up MongoDB

**Option A: Using Docker Compose (Recommended)**

```bash
# Start MongoDB in Docker
docker compose up -d
```

This will start MongoDB on `localhost:27017` with:
- Username: `admin`
- Password: `changemeinproduction`
- Database: `cafe_finder` (created automatically)

**Option B: Using MongoDB Compass**

If you prefer to use MongoDB Compass or an existing MongoDB instance:
- Connect to `mongodb://localhost:27017`
- The database `cafe_finder` will be created automatically on first run

### 3. Configure Frontend Environment Variables

Create `frontend/.env` file:

```env
VITE_GOOGLE_MAPS_API_KEY=your_google_maps_api_key_here
VITE_API_URL=  # Leave empty for local development (uses proxy)
```

**Getting a Google Maps API Key:**
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select an existing one
3. Enable: **Maps JavaScript API** and **Places API**
4. Create credentials (API Key)
5. Add the key to your `frontend/.env` file

**Note:** Never commit `.env` files to Git. They are protected by `.gitignore`.

### 4. Install Frontend Dependencies

```bash
cd frontend
npm install
```

### 5. Run the Application

You'll need three terminals running:

**Terminal 1 - MongoDB (if using Docker)**
```bash
docker compose up -d
```

**Terminal 2 - Backend**
```bash
cd backend
./mvnw spring-boot:run
# OR if you have Maven installed globally:
mvn spring-boot:run
```

**Terminal 3 - Frontend**
```bash
cd frontend
npm run dev
```

### 6. Access the Application

- **Frontend:** http://localhost:5173
- **Backend API:** http://localhost:8082
- **Health Check:** http://localhost:8082/api/health

## Backend Environment Variables (Optional)

For local development, the backend uses defaults from `application.properties`. You can override these with environment variables:

- `MONGODB_URI`: MongoDB connection string (default: `mongodb://localhost:27017/cafe_finder`)
- `CORS_ALLOWED_ORIGINS`: Comma-separated list of allowed origins (default: `http://localhost:5173`)
- `CAFEFINDER_APP_JWT_SECRET`: JWT secret key (default: `changemeinproduction`)
- `PORT`: Server port (default: `8082`)


## Features Overview

### Authentication & User Management
- User registration and login with JWT tokens (hashed passwords for security)
- Role-based access control (USER, OWNER, ADMIN)
- User profiles with social features
- Review reputation system

### Cafe Discovery
- Advanced search with multiple filters (wifi, seating, work-friendly, price range, ratings)
- Location-based search with GPS coordinates
- Map view with interactive markers
- Popular cafes and trending locations
- Comprehensive cafe profiles with amenities, hours, and menu items

### Reviews & Ratings
- Multi-dimensional ratings (overall, coffee, taste)
- Taste notes and detailed feedback
- Amenity verification by reviewers
- Social features (likes, helpful votes)

### Busy Hours Tracking
- Community-reported busy hours
- Current cafe status updates
- Historical trend analysis

### Maps & Location
- Interactive Google Maps integration
- GPS-based nearby search
- Radius filtering
- Location visualization
- Clickable cafe markers

## Demo Accounts

The application creates sample data on first run. You can use these demo accounts:

- **Username:** `coffeelover` / **Password:** `password123`
- **Username:** `atlantalocal` / **Password:** `password123`
- **Username:** `admin` / **Password:** `admin123`
- **Username:** `admin2` / **Password:** `Admin2024!`
- **Username:** `admin3` / **Password:** `SecurePass123!`
## Architecture

### Frontend (React 18)
- Modern component architecture
- React Router for navigation
- Context API for state management
- Tailwind CSS for styling
- Axios for API communication
- Vite for fast development and building

### Backend (Spring Boot 3)
- REST API with comprehensive endpoints
- JWT authentication
- MongoDB data persistence
- Real-time data processing
- Role-based security
- CommandLineRunner for database seeding

### Database (MongoDB)
- Document-based data storage
- Efficient querying and indexing
- Flexible schema for rapid development
- Collections: `cafes`, `reviews`, `users`, `busy_hours`, `claim_requests`

## Important Notes

### Google Maps API Usage
- **Google Maps API** is used for displaying maps and fetching photos
- **Google Places API** is NOT used to fetch new cafes - all cafes come from the database
- On first run, the application seeds the database with static sample cafes
- No external API calls are made to fetch new cafe data

### Data Seeding
- On first startup, the application automatically creates:
  - Sample users (including admin accounts)
  - Sample cafes (10 Atlanta-area coffee shops)
- If the database already has data, it will not overwrite existing records
- Admin accounts are created if they don't exist

## Deployment

This application is configured for deployment on **Render** using the `render.yaml` configuration file.

### Render Setup

1. **Connect Repository:** Link your GitHub repository to Render
2. **Configure Services:** Render will automatically detect and create services from `render.yaml`:
   - Backend service (Docker-based Spring Boot application)
   - Frontend service (Static site from `frontend/dist`)
3. **Set Environment Variables** in Render dashboard:
   - `MONGODB_URI`: Your MongoDB Atlas connection string
   - `CAFEFINDER_APP_JWT_SECRET`: Strong JWT secret key
   - `CORS_ALLOWED_ORIGINS`: Your frontend URL (e.g., `https://your-app.onrender.com`)
   - `GOOGLE_PLACES_API_KEY`: (Optional, not used for fetching cafes)
   - `VITE_API_URL`: Your backend URL (for frontend)
   - `VITE_GOOGLE_MAPS_API_KEY`: Your Google Maps API key (for frontend)
   - `VITE_GOOGLE_PLACES_API_KEY`: (Optional, for frontend)

### Deployment Notes

- Backend runs as a Docker container (see `backend/Dockerfile`)
- Frontend is built and served as static files
- MongoDB should be hosted separately (MongoDB Atlas recommended)
- The `render.yaml` file handles service configuration automatically

## Production Considerations

1. **Environment Variables:** Set up proper environment variables in Render dashboard
2. **API Keys:** Secure your Google Maps API key and restrict it by domain
3. **Database:** Use MongoDB Atlas or a dedicated MongoDB instance
4. **Security:** 
   - Change default JWT secret
   - Review and harden security settings
   - Set proper CORS origins to your Render frontend URL
5. **Performance:** Add caching and CDN for static assets
6. **Monitoring:** Use Render's built-in logging and monitoring tools
7. **Authentication:** Public endpoints for search/read; POST endpoints require JWT authentication

## Customization

The application is built with modularity in mind. You can:
- Add new cafe amenities
- Customize the rating system
- Integrate additional map providers
- Add photo upload functionality
- Implement push notifications
- Add social features
- Extend models to add more feature fields (wifi, bathrooms, alternative milks, etc.)

## Troubleshooting

### Backend won't start
- Check if MongoDB is running: `docker compose ps`
- Verify MongoDB connection string in `application.properties`
- Check for port conflicts (default port is 8082)

### Frontend can't connect to backend
- Verify backend is running on http://localhost:8082
- Check CORS settings in `application.properties`
- Ensure `VITE_API_URL` is empty in `.env` for local development (uses proxy)

### Maps not displaying
- Verify `VITE_GOOGLE_MAPS_API_KEY` is set in `frontend/.env`
- Check that Maps JavaScript API and Places API are enabled in Google Cloud Console
- Check browser console for API key errors

### No cafes displaying
- Check backend logs for errors
- Verify database connection
- Check that seed data was created (check backend startup logs)
- Try accessing http://localhost:8082/api/cafes/public/search directly

## License

[Add your license here]
