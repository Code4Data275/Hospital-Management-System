import React from "react";

function Sidebar({ activePage, setActivePage }) {
    const menuItems = [
        "Dashboard",
        "Doctors",
        "Patients",
        "Appointments",
        "Book Appointment"
    ];

    return (

        <aside className="sidebar">
            <h2 className="logo">MediCare</h2>
            <p className="menu-heading">MAIN MENU</p>
            <nav>

                {menuItems.map((item) => (

                    <button
                        key={item}
                        className={
                            activePage === item
                                ? "nav-item active"
                                : "nav-item"
                        }
                        onClick={() => setActivePage(item)}
                    >
                        {item}
                    </button>

                ))}

            </nav>

        </aside>

    );
}

export default Sidebar;
