import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';

// We will create these actual components next!
const Home = () => <h1>Home Page (Movies List)</h1>;
const Login = () => <h1>Login Page</h1>;
const SignUp = () => <h1>Sign Up Page</h1>;
const MovieDetails = () => <h1>Movie Details & Showtimes</h1>;
const BookTicket = () => <h1>Seat Selection</h1>;

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<SignUp />} />
        <Route path="/movie/:id" element={<MovieDetails />} />
        <Route path="/book/:showtimeId" element={<BookTicket />} />
      </Routes>
    </Router>
  );
}

export default App;