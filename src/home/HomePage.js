import React from "react";
import './HomePage.css';

const HomePage = () => {
    return (
        <div className="home">
            {/* HEADER / BANNER ROOM SECTION */}
            <section className="hero">
                <div className="hero-content">
                    <h1>Welcome to Study Heaven</h1>
                    <p>Your gateway to online learning and collaboration.</p>
                </div>
            </section>

            <section className="features">
                <h2>Features</h2>
                <ul>
                    <li>📚 Access a wide range of courses</li>
                    <li>👩‍🏫 Connect with expert tutors</li>
                    <li>📝 Participate in interactive quizzes and assignments</li>
                    <li>💬 Join study groups and forums</li>
                </ul>
            </section>

            <section className="events">
                <h2>Upcoming Events</h2>
                <ul>
                    <li>📅 Webinar on Advanced JavaScript - March 15</li>
                    <li>📅 Workshop on Data Science - April 10</li>
                    <li>📅 Coding Bootcamp - May 5</li>
                </ul>
            </section>

            <section className="how-it-works">
                <h2>How It Works</h2>
                <p>1. Sign up for an account.</p>
                <p>2. Browse and enroll in courses.</p>
                <p>3. Start learning and collaborating!</p>
            </section>
        </div>
    );
}

export default HomePage;