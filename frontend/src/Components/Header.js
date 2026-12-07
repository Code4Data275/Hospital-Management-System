import React from "react";

function Header({ activePage }) {
    return (

        <header className="header">

            <h3>{activePage}</h3>

            <div className="admin-info">
                <span>Hospital Admin</span>
            </div>

        </header>

    );

}

export default Header;
