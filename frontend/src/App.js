import React, { useState } from "react";
import "./App.css";

import Sidebar from "./Components/Sidebar";
import Header from "./Components/Header";

import Dashboard from "./Pages/Dashboard";
import Doctors from "./Pages/Doctors";
import Patients from "./Pages/Patients";
import Appointments from "./Pages/Appointment";
import BookAppointment from "./Pages/BookingAppointment";

function App() {
  const [activePage, setActivePage] = useState("Dashboard");

  return (
    <div className="dashboard">

      <Sidebar
        activePage={activePage}
        setActivePage={setActivePage}
      />

      <Header activePage={activePage} />

      <main className="main">

        {activePage === "Dashboard" && <Dashboard />}
        {activePage === "Doctors" && <Doctors />}
        {activePage === "Patients" && <Patients />}
		{activePage === "Appointments" && <Appointments />}
		{activePage === "Book Appointment" && <BookAppointment />}
		
        {activePage !== "Dashboard" &&
         activePage !== "Doctors" &&
         activePage !== "Patients" && 
		 activePage !== "Appointments" && 
		 activePage !== "Book Appointment" &&(
          <h2>{activePage} page coming soon...</h2>
        )}

      </main>
    </div>
  );
}

export default App;