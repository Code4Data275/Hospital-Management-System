
import React, { useEffect, useState } from "react";
import API_BASE_URL from "../api";

function Appointments() {
    const [appointments, setAppointments] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        fetch(`${API_BASE_URL}/appointments`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to fetch appointments");
                }

                return response.json();
            })
            .then(data => {
                setAppointments(data);
            })
            .catch(err => {
                setError(err.message);
            })
            .finally(() => {
                setLoading(false);
            });
    }, []);

    if (loading) {
        return <p>Loading appointments...</p>;
    }

    if (error) {
        return <p className="error-message">{error}</p>;
    }

    return (
        <div className="appointments-page">

            <div className="page-heading">
                <div>
                    <h2>Appointments Management</h2>
                    <p>View all booked appointments.</p>
                </div>

                <span className="doctor-count">
                    Total Appointments: {appointments.length}
                </span>
            </div>

            <div className="doctor-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Appointment ID</th>
                            <th>Patient</th>
                            <th>Doctor</th>
                            <th>Date</th>
                            <th>Time</th>
                        </tr>
                    </thead>

                    <tbody>
                        {appointments.map(appointment => (
                            <tr key={appointment.appointmentId}>
                                <td>{appointment.appointmentId}</td>
                                <td>{appointment.patient?.name || "-"}</td>
                                <td>{appointment.doctor?.name || "-"}</td>
                                <td>{appointment.appointmentDate}</td>
                                <td>{appointment.appointmentTime}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>

                {appointments.length === 0 && (
                    <p>No appointments booked yet.</p>
                )}
            </div>

        </div>
    );
}

export default Appointments;
