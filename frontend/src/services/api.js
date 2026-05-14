import axios from 'axios';

const api = axios.create({
    baseURL: 'http://localhost:8080/api',
});

// We will add a token interceptor here later for logged-in users!

export default api;