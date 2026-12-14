import React, { useEffect, useState } from 'react'
import axios from 'axios'

const Product = () => {
  const [user , setuser] = useState([])


  console.log("user",user)


  const fatchUsers = async () => {
    try {

      const currentuser = await axios.get("http://localhost:5000/api/employees")

      setuser(currentuser.data.data)
      
    } catch (error) {
      console.log(error.message,"somting api error")
      
    }

  }

  useEffect(() => {

    fatchUsers()

  },[])


  return (
    <>
    <div className='flex items-center justify-center flex-col'>
      <h1>Product</h1>
      {user ?  user.map((u) => (
        <div key={u._id} className='flex items-center justify-between gap-4'>
          <p>name: {u.employeeName}</p>
          <p>email: {u.email}</p>
          <p>type: {u.occupation}</p>
        </div>
      )) : <div>not avalebial</div>}
    </div>
    </>
  )
}

export default Product
