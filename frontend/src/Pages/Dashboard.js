
import React, { useEffect, useState } from "react";

function Dashboard() {

    const [doctors, setDoctors] = useState([]);
    const [patients, setPatients] = useState([]);
    const [appointments, setAppointments] = useState([]);

    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {

        const fetchDashboardData = async () => {

            try {

                const [doctorResponse, patientResponse, appointmentResponse] =
                    await Promise.all([
                        fetch("http://localhost:8080/api/doctors"),
                        fetch("http://localhost:8080/api/patients"),
                        fetch("http://localhost:8080/api/appointments")
                    ]);

                if (!doctorResponse.ok ||
                    !patientResponse.ok ||
                    !appointmentResponse.ok) {
                    throw new Error("Failed to load dashboard data");
                }

                const doctorData = await doctorResponse.json();
                const patientData = await patientResponse.json();
                const appointmentData = await appointmentResponse.json();

                setDoctors(doctorData);
                setPatients(patientData);
                setAppointments(appointmentData);

            } catch (err) {

                setError(err.message);

            } finally {

                setLoading(false);

            }
        };

        fetchDashboardData();

    }, []);

    const statistics = [

        {
            title: "Total Doctors",
            value: doctors.length,
            icon: "🩺"
        },

        {
            title: "Total Patients",
            value: patients.length,
            icon: "👥"
        },

        {
            title: "Appointments",
            value: appointments.length,
            icon: "📅"
        },

        {
            title: "Available Doctors",
            value: doctors.filter(doctor => doctor.available).length,
            icon: "✅"
        }

    ];

    if (loading) {
        return <p>Loading dashboard...</p>;
    }

    if (error) {
        return <p className="error-message">{error}</p>;
    }

    return (

        <div className="dashboard-content">

            <div className="welcome-section">

                <h2>Welcome to MediCare!</h2>

                <p>
                    Here's what's happening in your hospital today.
                </p>

            </div>

            {/* Statistics Cards */}

            <div className="stats-grid">

                {statistics.map((item) => (

                    <div className="stat-card" key={item.title}>

                        <div>

                            <p>{item.title}</p>

                            <h2>{item.value}</h2>

                        </div>

                        <span className="stat-icon">
                            {item.icon}
                        </span>

                    </div>

                ))}

            </div>

            {/* Recent Appointments */}

            <div className="recent-section">

                <h3>Recent Appointments</h3>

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

                        {appointments.length > 0 ? (

                            [...appointments].reverse().slice(0, 5).map(appointment => (

                                <tr key={appointment.appointmentId}>

                                    <td>{appointment.appointmentId}</td>

                                    <td>{appointment.patient?.name}</td>

                                    <td>{appointment.doctor?.name}</td>

                                    <td>{appointment.appointmentDate}</td>

                                    <td>{appointment.appointmentTime}</td>

                                </tr>

                            ))

                        ) : (

                            <tr>
                                <td colSpan="5">
                                    No appointments booked yet.
                                </td>
                            </tr>

                        )}

                    </tbody>

                </table>

            </div>

        </div>

    );

}

export default Dashboard;
