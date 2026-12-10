
import React, { useEffect, useState } from "react";
import API_BASE_URL from "../api";

function Patients() {
    const [patients, setPatients] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);

    const [formData, setFormData] = useState({
        name: "",
        age: "",
        disease: "",
        contactNumber: "",
        email: ""
    });

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const fetchPatients = () => {
        fetch(`${API_BASE_URL}/patients`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to fetch patients");
                }
                return response.json();
            })
            .then(data => {
                setPatients(data);
                setError("");
            })
            .catch(err => {
                setError("Unable to load patients: " + err.message);
            })
            .finally(() => {
                setLoading(false);
            });
    };

    useEffect(() => {
        fetchPatients();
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
            const response = await fetch(`${API_BASE_URL}/patients`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    ...formData,
                    age: Number(formData.age)
                })
            });

            if (!response.ok) {
                throw new Error("Patient registration failed");
            }

            const newPatient = await response.json();

            setPatients([...patients, newPatient]);

            setMessage(
                "Patient registered successfully! Patient ID: " +
                newPatient.patientId
            );

            setFormData({
                name: "",
                age: "",
                disease: "",
                contactNumber: "",
                email: ""
            });

            setShowForm(false);

        } catch (err) {
            setError(err.message);
        }
    };

    if (loading) {
        return <p>Loading patients...</p>;
    }

    return (
        <div className="patients-page">

            <div className="page-heading">
                <div>
                    <h2>Patients Management</h2>
                    <p>View and manage registered patients.</p>
                </div>

                <button
                    className="register-btn"
                    onClick={() => setShowForm(!showForm)}
                >
                    {showForm ? "Close Form" : "+ Register Patient"}
                </button>
            </div>

            {message && (
                <p className="success-message">{message}</p>
            )}

            {error && (
                <p className="error-message">{error}</p>
            )}

            {showForm && (
                <div className="registration-card">
                    <h3>Patient Registration</h3>

                    <form onSubmit={handleSubmit}>
                        <label>Patient Name</label>
                        <input
                            type="text"
                            name="name"
                            value={formData.name}
                            onChange={handleChange}
                            placeholder="Enter patient name"
                            required
                        />

                        <label>Age</label>
                        <input
                            type="number"
                            name="age"
                            value={formData.age}
                            onChange={handleChange}
                            min="1"
                            max="120"
                            placeholder="Enter age"
                            required
                        />

                        <label>Disease / Medical Condition</label>
                        <input
                            type="text"
                            name="disease"
                            value={formData.disease}
                            onChange={handleChange}
                            placeholder="Enter medical condition"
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
                            Register Patient
                        </button>
                    </form>
                </div>
            )}

            <div className="page-heading">
                <h3>Registered Patients</h3>

                <span className="doctor-count">
                    Total Patients: {patients.length}
                </span>
            </div>

            <div className="doctor-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Patient ID</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Disease</th>
                            <th>Contact</th>
                            <th>Email</th>
                        </tr>
                    </thead>

                    <tbody>
                        {patients.map(patient => (
                            <tr key={patient.patientId}>
                                <td>{patient.patientId}</td>
                                <td>{patient.name}</td>
                                <td>{patient.age}</td>
                                <td>{patient.disease}</td>
                                <td>{patient.contactNumber || "-"}</td>
                                <td>{patient.email || "-"}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>

                {patients.length === 0 && (
                    <p>No patients registered.</p>
                )}
            </div>

        </div>
    );
}

export default Patients;
