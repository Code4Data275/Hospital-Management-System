
import React, { useEffect, useState } from "react";
import API_BASE_URL from "../api";

function Doctors() {
    const [doctors, setDoctors] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);

    const [selectedDate, setSelectedDate] = useState("");
    const [selectedTime, setSelectedTime] = useState("");
    const [availability, setAvailability] = useState({});
    const [checking, setChecking] = useState(false);

    const [formData, setFormData] = useState({
        name: "",
        specialization: "",
        contactNumber: "",
        email: ""
    });

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const fetchDoctors = async () => {
        try {
            const response = await fetch(`${API_BASE_URL}/doctors`);

            if (!response.ok) {
                throw new Error("Failed to fetch doctors");
            }

            const data = await response.json();

            setDoctors(data);
            setError("");

        } catch (err) {
            setError("Unable to load doctors. " + err.message);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchDoctors();
    }, []);

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        try {
            const response = await fetch(`${API_BASE_URL}/doctors`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(formData)
            });

            if (!response.ok) {
                throw new Error("Doctor registration failed");
            }

            const newDoctor = await response.json();

            setMessage(
                "Doctor registered successfully! Doctor ID: " +
                newDoctor.doctorId
            );

            setFormData({
                name: "",
                specialization: "",
                contactNumber: "",
                email: ""
            });

            setShowForm(false);

            await fetchDoctors();

        } catch (err) {
            setError(err.message);
        }
    };

    const checkAvailability = async () => {
        if (!selectedDate || !selectedTime) {
            setError("Please select both date and time.");
            return;
        }

        setChecking(true);
        setError("");

        const results = {};

        try {
            for (const doctor of doctors) {
                const response = await fetch(
                    `${API_BASE_URL}/appointments/check-availability?doctorId=${doctor.doctorId}&date=${selectedDate}&time=${selectedTime}`
                );

                if (!response.ok) {
                    throw new Error("Could not check availability.");
                }

                results[doctor.doctorId] = await response.json();
            }

            setAvailability(results);

        } catch (err) {
            setError(err.message);
        } finally {
            setChecking(false);
        }
    };

    if (loading) {
        return <p>Loading doctors...</p>;
    }

    return (
        <div className="doctors-page">

            <div className="page-heading">
                <div>
                    <h2>Doctors Management</h2>
                    <p>View and manage registered doctors.</p>
                </div>

                <div className="doctor-actions">
                    <button
                        className="refresh-btn"
                        onClick={fetchDoctors}
                    >
                        ↻ Refresh
                    </button>

                    <button
                        className="register-btn"
                        onClick={() => {
                            setShowForm(!showForm);
                            setMessage("");
                            setError("");
                        }}
                    >
                        {showForm ? "Close Form" : "+ Register Doctor"}
                    </button>
                </div>
            </div>

            {message && (
                <p className="success-message">{message}</p>
            )}

            {error && (
                <p className="error-message">{error}</p>
            )}

            {showForm && (
                <div className="registration-card">
                    <h3>Doctor Registration</h3>

                    <form onSubmit={handleSubmit}>
                        <label>Doctor Name</label>
                        <input
                            type="text"
                            name="name"
                            value={formData.name}
                            onChange={handleChange}
                            placeholder="Enter doctor name"
                            required
                        />

                        <label>Specialization</label>
                        <input
                            type="text"
                            name="specialization"
                            value={formData.specialization}
                            onChange={handleChange}
                            placeholder="Enter specialization"
                            required
                        />

                        <label>Contact Number</label>
                        <input
                            type="tel"
                            name="contactNumber"
                            value={formData.contactNumber}
                            onChange={handleChange}
                            pattern="[0-9]{10}"
                            maxLength="10"
                            placeholder="10-digit mobile number"
                            required
                        />

                        <label>Email Address</label>
                        <input
                            type="email"
                            name="email"
                            value={formData.email}
                            onChange={handleChange}
                            placeholder="Enter email address"
                            required
                        />

                        <button type="submit" className="register-btn">
                            Register Doctor
                        </button>
                    </form>
                </div>
            )}

            <div className="availability-checker">
                <h3>Check Doctor Availability</h3>

                <div className="availability-inputs">
                    <input
                        type="date"
                        value={selectedDate}
                        onChange={e => {
                            setSelectedDate(e.target.value);
                            setAvailability({});
                        }}
                    />

                    <input
                        type="time"
                        value={selectedTime}
                        onChange={e => {
                            setSelectedTime(e.target.value);
                            setAvailability({});
                        }}
                    />

                    <button
                        onClick={checkAvailability}
                        disabled={checking}
                    >
                        {checking ? "Checking..." : "Check Availability"}
                    </button>
                </div>
            </div>

            <div className="page-heading">
                <h3>Registered Doctors</h3>

                <span className="doctor-count">
                    Total Doctors: {doctors.length}
                </span>
            </div>

            <div className="doctor-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Doctor ID</th>
                            <th>Name</th>
                            <th>Specialization</th>
                            <th>Contact</th>
                            <th>Email</th>
                            <th>Availability</th>
                        </tr>
                    </thead>

                    <tbody>
                        {doctors.map(doctor => (
                            <tr key={doctor.doctorId}>
                                <td>{doctor.doctorId}</td>
                                <td>{doctor.name}</td>
                                <td>{doctor.specialization}</td>
                                <td>{doctor.contactNumber || "-"}</td>
                                <td>{doctor.email || "-"}</td>

                                <td>
                                    {availability[doctor.doctorId] === undefined ? (
                                        <span className="not-checked">
                                            Not Checked
                                        </span>
                                    ) : (
                                        <span
                                            className={
                                                availability[doctor.doctorId]
                                                    ? "available"
                                                    : "unavailable"
                                            }
                                        >
                                            {availability[doctor.doctorId]
                                                ? "Available"
                                                : "Unavailable"}
                                        </span>
                                    )}
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>

                {doctors.length === 0 && (
                    <p>No doctors registered.</p>
                )}
            </div>

        </div>
    );
}

export default Doctors;
