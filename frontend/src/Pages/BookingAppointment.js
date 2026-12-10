
import React, { useEffect, useState } from "react";
import API_BASE_URL from "../api";

function BookAppointment() {
    const [patients, setPatients] = useState([]);
    const [doctors, setDoctors] = useState([]);

    const [patientId, setPatientId] = useState("");
    const [doctorId, setDoctorId] = useState("");
    const [date, setDate] = useState("");
    const [time, setTime] = useState("");

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const [availability, setAvailability] = useState(null);
    const [checking, setChecking] = useState(false);

    useEffect(() => {
        fetch(`${API_BASE_URL}/patients`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to fetch patients");
                }
                return response.json();
            })
            .then(data => setPatients(data))
            .catch(err => setError(err.message));

        fetch(`${API_BASE_URL}/doctors/available`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to fetch doctors");
                }
                return response.json();
            })
            .then(data => setDoctors(data))
            .catch(err => setError(err.message));

    }, []);

    const checkAvailability = async () => {
        if (!doctorId || !date || !time) {
            setAvailability(null);
            return;
        }

        setChecking(true);
        setAvailability(null);
        setError("");

        try {
            const response = await fetch(
                `${API_BASE_URL}/appointments/check-availability?doctorId=${doctorId}&date=${date}&time=${time}`
            );

            if (!response.ok) {
                throw new Error("Unable to check availability");
            }

            const result = await response.json();
            setAvailability(result);

        } catch (err) {
            setError(err.message);
        } finally {
            setChecking(false);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        const appointmentData = {
            doctorId: Number(doctorId),
            patientId: Number(patientId),
            date: date,
            time: time
        };

        try {
            const response = await fetch(
                `${API_BASE_URL}/appointments/book`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(appointmentData)
                }
            );

            const data = await response.json();

            if (!response.ok) {
                throw new Error(
                    typeof data === "string"
                        ? data
                        : "Appointment booking failed"
                );
            }

            setMessage("Appointment booked successfully!");

            // Refresh available doctors after booking
            const doctorResponse = await fetch(
                `${API_BASE_URL}/doctors/available`
            );

            if (doctorResponse.ok) {
                const updatedDoctors = await doctorResponse.json();
                setDoctors(updatedDoctors);
            }

            setPatientId("");
            setDoctorId("");
            setDate("");
            setTime("");
            setAvailability(null);

        } catch (err) {
            setError(err.message);
        }
    };

    return (
        <div className="booking-page">

            <div className="page-heading">
                <div>
                    <h2>Book Appointment</h2>
                    <p>Schedule a new patient appointment.</p>
                </div>
            </div>

            <div className="booking-card">

                <form onSubmit={handleSubmit}>

                    <label>Select Patient</label>

                    <select
                        value={patientId}
                        onChange={e => setPatientId(e.target.value)}
                        required
                    >
                        <option value="">Choose Patient</option>

                        {patients.map(patient => (
                            <option
                                key={patient.patientId}
                                value={patient.patientId}
                            >
                                {patient.name}
                            </option>
                        ))}
                    </select>

                    <label>Select Doctor</label>

                    <select
                        value={doctorId}
                        onChange={e => {
                            setDoctorId(e.target.value);
                            setAvailability(null);
                        }}
                        required
                    >
                        <option value="">Choose Doctor</option>

                        {doctors.map(doctor => (
                            <option
                                key={doctor.doctorId}
                                value={doctor.doctorId}
                            >
                                {doctor.name} - {doctor.specialization}
                            </option>
                        ))}
                    </select>

                    <label>Appointment Date</label>

                    <input
                        type="date"
                        value={date}
                        onChange={e => {
                            setDate(e.target.value);
                            setAvailability(null);
                        }}
                        required
                    />

                    <label>Appointment Time</label>

                    <input
                        type="time"
                        value={time}
                        onChange={e => {
                            setTime(e.target.value);
                            setAvailability(null);
                        }}
                        required
                    />

                    <button
                        type="button"
                        onClick={checkAvailability}
                        disabled={checking || !doctorId || !date || !time}
                    >
                        {checking ? "Checking..." : "Check Availability"}
                    </button>

                    {availability === true && (
                        <p className="success-message">
                            Doctor is available for this time slot!
                        </p>
                    )}

                    {availability === false && (
                        <p className="error-message">
                            Doctor is unavailable for this time slot.
                        </p>
                    )}

                    <button
                        type="submit"
                        className="book-btn"
                        disabled={checking || availability !== true}
                    >
                        Book Appointment
                    </button>

                </form>

                {message && (
                    <p className="success-message">{message}</p>
                )}

                {error && (
                    <p className="error-message">{error}</p>
                )}

            </div>
        </div>
    );
}

export default BookAppointment;
