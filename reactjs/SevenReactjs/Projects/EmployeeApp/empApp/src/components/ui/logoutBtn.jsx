import React from 'react'
import axios from 'axios'

const LogoutBtn = () => {

  const HandelLogut = async () => {
    try {
      await axios.post("http://localhost:5000/api/employees/logout")
      
    } catch (error) {
      console.log(error ,"api eror")
      
    }

  }

  return (
    <div>
      <button onClick={HandelLogut} className=' text-red-500 px-2 rounded' >Logout</button>
    </div>
  )
}

export default LogoutBtn
