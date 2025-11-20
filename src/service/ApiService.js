import axios from "axios";

export default class ApiService {
    static BASE_URL = 'http://localhost:8080';

    static getHeader() {
        const token = localStorage.getItem('token');
        return {
            Authorization: `Bearer ${token}`
        };
    }

    /** AUTH */

    static async registerUser(registration) {
        const response = await axios.post(`${this.BASE_URL}/user/register`, registration);
        return response.data;
    }

    static async loginUser(loginDetails) {
        const response = await axios.post(`${this.BASE_URL}/user/login`, loginDetails);
        console.log('API response:', response);
        return response.data;
    }

    /** AUTHENTICATION CHECKER */
    static logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('role');
    }

    static isAuthenticated() {
        const token = localStorage.getItem('token');
        return !!token;
    }

    static isAdmin() {
        const role = localStorage.getItem('role');
        console.log('Retrieved role (isAdmin):', role);
        return role === 'ROLE_ADMIN';
    }
    
    static isUser() {
        const role = localStorage.getItem('role');
        console.log('Retrieved role (isUser):', role);
        return role === 'ROLE_USER';
    }

    static async getAllCourses() {
        const result = await axios.get(`${this.BASE_URL}/course/getall`, { headers: this.getHeader() });
        return result.data;
    }

    static async getCourseById(courseId) {
        const result = await axios.get(`${this.BASE_URL}/course/get/${courseId}`, { headers: this.getHeader() });
        return result.data;
    }

    static async createQuiz(category, title) {
        try {
            const response = await axios.post(`${this.BASE_URL}/quiz/create`, null, {
                params: { category, title },
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error creating quiz:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async getQuizQuestions(quizId) {
        try {
            const response = await axios.get(`${this.BASE_URL}/quiz/get/${quizId}`, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error fetching quiz questions:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async submitQuiz(quizId, responses) {
        try {
            const response = await axios.post(`${this.BASE_URL}/quiz/submit/${quizId}`, responses, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error submitting quiz:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async addNote(noteData) {
        try {
            const response = await axios.post(`${this.BASE_URL}/notes/add`, noteData, {
                headers: this.getHeader()
            });
            console.log("Notes Added")
            return response.data;
        } catch (error) {
            console.error('Error adding note:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async updateNote(id, noteData) {
        if (!id) {
            throw new Error('The given id must not be null');
        }
    
        try {
            const response = await axios.put(`${this.BASE_URL}/notes/update/${id}`, noteData, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error updating note:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async deleteNote(id) {
        try {
            const response = await axios.delete(`${this.BASE_URL}/notes/delete/${id}`, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error deleting note:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async addVideo(videoData) {
        try {
            const response = await axios.post(`${this.BASE_URL}/videos/add`, videoData, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error adding video:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async updateVideo(id, videoData) {
        try {
            const response = await axios.put(`${this.BASE_URL}/videos/update/${id}`, videoData, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error updating video:', error.response ? error.response.data : error.message);
            throw error;
        }
    }

    static async deleteVideo(id) {
        try {
            const response = await axios.delete(`${this.BASE_URL}/videos/delete/${id}`, {
                headers: this.getHeader()
            });
            return response.data;
        } catch (error) {
            console.error('Error deleting video:', error.response ? error.response.data : error.message);
            throw error;
        }
    }
}