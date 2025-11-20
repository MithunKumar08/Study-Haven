import React, { useState } from 'react';
import ApiService from '../service/ApiService';
import './AddSources.css';

function SourceManager() {
    const [id, setId] = useState('');
    const [notesTitle, setNotesTitle] = useState('');
    const [notesPdf, setNotesPdf] = useState('');
    const [courseId, setCourseId] = useState('');
    const [videoTitle, setVideoTitle] = useState('');
    const [videoUrl, setVideoUrl] = useState('');
    const [error, setError] = useState('');
    const [section, setSection] = useState('notes'); // 'notes', 'videos'
    const [action, setAction] = useState('addNote'); // 'addNote', 'updateNote', 'deleteNote', 'addVideo', 'updateVideo', 'deleteVideo'

    const handleNoteSubmit = async (e) => {
        e.preventDefault();

        if (action !== 'deleteNote' && (!notesTitle || !notesPdf)) {
            setError('Please fill in all fields.');
            setTimeout(() => setError(''), 5000);
            return;
        }

        try {
            let response;
            const noteData = { notesTitle, notesPdf, courseId };

            if (action === 'addNote') {
                response = await ApiService.addNote(noteData);
                console.log('Note added:', response);
            } else if (action === 'updateNote') {
                response = await ApiService.updateNote(id, noteData);
                console.log('Note updated:', response);
            } else if (action === 'deleteNote') {
                response = await ApiService.deleteNote(id);
                console.log('Note deleted:', response);
            }

            // Clear form fields
            setId('');
            setNotesTitle('');
            setNotesPdf('');
            setCourseId('');
        } catch (error) {
            setError(error.response?.data?.message || error.message);
            setTimeout(() => setError(''), 5000);
        }
    };

    const handleVideoSubmit = async (e) => {
        e.preventDefault();

        if (action !== 'deleteVideo' && (!videoTitle || !videoUrl)) {
            setError('Please fill in all fields.');
            setTimeout(() => setError(''), 5000);
            return;
        }

        try {
            let response;
            const videoData = { videoTitle, videoUrl, courseId };

            if (action === 'addVideo') {
                response = await ApiService.addVideo(videoData);
                console.log('Video added:', response);
            } else if (action === 'updateVideo') {
                response = await ApiService.updateVideo(id, videoData);
                console.log('Video updated:', response);
            } else if (action === 'deleteVideo') {
                response = await ApiService.deleteVideo(id);
                console.log('Video deleted:', response);
            }

            // Clear form fields
            setId('');
            setVideoTitle('');
            setVideoUrl('');
            setCourseId('');
        } catch (error) {
            setError(error.response?.data?.message || error.message);
            setTimeout(() => setError(''), 5000);
        }
    };

    return (
        <div className="source-manager-container">
            <h2>Source Manager</h2>
            {error && <p className="error-message">{error}</p>}
            <div className="section-buttons">
                <button onClick={() => setSection('notes')}>Notes</button>
                <button onClick={() => setSection('videos')}>Videos</button>
            </div>
            {section === 'notes' && (
                <>
                    <div className="action-buttons">
                        <button onClick={() => setAction('addNote')}>Add Note</button>
                        <button onClick={() => setAction('updateNote')}>Update Note</button>
                        <button onClick={() => setAction('deleteNote')}>Delete Note</button>
                    </div>
                    {action === 'addNote' && (
                        <form onSubmit={handleNoteSubmit}>
                            <div className="form-group">
                                <label>Notes Title:</label>
                                <input
                                    type="text"
                                    value={notesTitle}
                                    onChange={(e) => setNotesTitle(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Notes PDF:</label>
                                <input
                                    type="text"
                                    value={notesPdf}
                                    onChange={(e) => setNotesPdf(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Course ID:</label>
                                <input
                                    type="number"
                                    value={courseId}
                                    onChange={(e) => setCourseId(e.target.value)}
                                />
                            </div>
                            <button type="submit">Add Note</button>
                        </form>
                    )}
                    {action === 'updateNote' && (
                        <form onSubmit={handleNoteSubmit}>
                            <div className="form-group">
                                <label>Note ID:</label>
                                <input
                                    type="text"
                                    value={id}
                                    onChange={(e) => setId(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Notes Title:</label>
                                <input
                                    type="text"
                                    value={notesTitle}
                                    onChange={(e) => setNotesTitle(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Notes PDF:</label>
                                <input
                                    type="text"
                                    value={notesPdf}
                                    onChange={(e) => setNotesPdf(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Course ID:</label>
                                <input
                                    type="number"
                                    value={courseId}
                                    onChange={(e) => setCourseId(e.target.value)}
                                />
                            </div>
                            <button type="submit">Update Note</button>
                        </form>
                    )}
                    {action === 'deleteNote' && (
                        <form onSubmit={handleNoteSubmit}>
                            <div className="form-group">
                                <label>Note ID:</label>
                                <input
                                    type="text"
                                    value={id}
                                    onChange={(e) => setId(e.target.value)}
                                    required
                                />
                            </div>
                            <button type="submit">Delete Note</button>
                        </form>
                    )}
                </>
            )}
           {section === 'videos' && (
                <>
                    <div className="action-buttons">
                        <button onClick={() => setAction('addVideo')}>Add Video</button>
                        <button onClick={() => setAction('updateVideo')}>Update Video</button>
                        <button onClick={() => setAction('deleteVideo')}>Delete Video</button>
                    </div>
                    {action === 'addVideo' && (
                        <form onSubmit={handleVideoSubmit}>
                            <div className="form-group">
                                <label>Video Title:</label>
                                <input
                                    type="text"
                                    value={videoTitle}
                                    onChange={(e) => setVideoTitle(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Video URL:</label>
                                <input
                                    type="text"
                                    value={videoUrl}
                                    onChange={(e) => setVideoUrl(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Course ID:</label>
                                <input
                                    type="number"
                                    value={courseId}
                                    onChange={(e) => setCourseId(e.target.value)}
                                />
                            </div>
                            <button type="submit">Add Video</button>
                        </form>
                    )}
                    {action === 'updateVideo' && (
                        <form onSubmit={handleVideoSubmit}>
                            <div className="form-group">
                                <label>Video ID:</label>
                                <input
                                    type="text"
                                    value={id}
                                    onChange={(e) => setId(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Video Title:</label>
                                <input
                                    type="text"
                                    value={videoTitle}
                                    onChange={(e) => setVideoTitle(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Video URL:</label>
                                <input
                                    type="text"
                                    value={videoUrl}
                                    onChange={(e) => setVideoUrl(e.target.value)}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label>Course ID:</label>
                                <input
                                    type="number"
                                    value={courseId}
                                    onChange={(e) => setCourseId(e.target.value)}
                                />
                            </div>
                            <button type="submit">Update Video</button>
                        </form>
                    )}
                    {action === 'deleteVideo' && (
                        <form onSubmit={handleVideoSubmit}>
                            <div className="form-group">
                                <label>Video ID:</label>
                                <input
                                    type="text"
                                    value={id}
                                    onChange={(e) => setId(e.target.value)}
                                    required
                                />
                            </div>
                            <button type="submit">Delete Video</button>
                        </form>
                    )}
                </>
            )}
        </div>
    );
}

export default SourceManager;