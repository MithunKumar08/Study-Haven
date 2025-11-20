import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import ApiService from '../service/ApiService';
import './Resource.css'

const Resource = () => {
    const { courseId } = useParams();
    const [course, setCourse] = useState(null);

    useEffect(() => {
        const fetchCourse = async () => {
            try {
                const response = await ApiService.getCourseById(courseId);
                console.log('Fetched course:', response);
                setCourse(response);
            } catch (error) {
                console.error('Error fetching course:', error.message);
            }
        };

        fetchCourse();
    }, [courseId]);

    return (
        <div className="resource-container">
            {course ? (
                <div>
                    <h2>{course.courseTitle}</h2>
                    <p>{course.courseDescription}</p>
                    <div>
                    <h3>Notes:</h3>
                    <ul>
                        {course.notes && course.notes.map((note) => (
                            <li key={note.notesId}>
                                <a href={note.notesPdf} target="_blank" rel="noopener noreferrer">
                                    {note.notesTitle}
                                </a>
                            </li>
                        ))}
                    </ul>
                    </div>

                    <div>
                    <h3>Videos:</h3>
                    <ul>
                        {course.video && course.video.map((video) => (
                            <li key={video.videoId}>
                                <a href={video.videoUrl} target="_blank" rel="noopener noreferrer">
                                    {video.videoTitle}
                                </a>
                            </li>
                        ))}
                    </ul>
                    </div>

                    <div>
                    <h3>Assignments:</h3>
                    <ul>
                        {course.assignments && course.assignments.map((assignment) => (
                            <li key={assignment.id}>
                                <p>{assignment.title}</p>
                                <p>{assignment.description}</p>
                                <p>{assignment.deadline}</p>
                            </li>
                        ))}
                    </ul>
                    </div>

                </div>
            ) : (
                <p>Loading course details...</p>
            )}
        </div>
    );
};

export default Resource;