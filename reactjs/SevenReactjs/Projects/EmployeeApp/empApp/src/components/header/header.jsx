import React from "react"
import { Link } from "react-router-dom"
import LogoutBtn from "../ui/logoutBtn"


const Header = ({user}) => {

    return (
        <>
        <div className="flex items-center justify-between px-10 py-3 bg-indigo-600 text-white ">
            <div>Logo</div>
            <div className="flex items-center justify-between gap-3">
                <Link to="/">home</Link>
                <Link to="/product">product</Link>
            {!user == true  ? <Link to="/login">login</Link> : <LogoutBtn /> }
                {/* <Link to="/register">register</Link> */}
            </div> 
        </div>
        </>
    )

}

export default Header