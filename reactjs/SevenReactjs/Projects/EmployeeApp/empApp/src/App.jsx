import { useState } from 'react'
import './App.css'

import { BrowserRouter, Routes, Route } from 'react-router-dom'
import Header from "../src/components/header/header"
import Homepage from './components/pages/homepage'
import LoginPage from './components/auth/LoginPage'
import RegisterPage from './components/auth/RegisterPage'
import Product from './components/pages/product'
import { useSelector } from "react-redux"



function App() {

  const currentUser = useSelector((state) => state.auth.isLoggedIn)
  // const [user,setUser] = useState("")

  // useState(() => {
  //   const fatchUser = async () => {
  //     await setUser(currentUser)
  //   }
  //   fatchUser()
  // },[])

  return (
    <>
    <BrowserRouter>
    <Header user={currentUser} />
    <Routes>
      <Route path='/' element={<Homepage />} />
      <Route path='/product' element={<Product />} />
      <Route path='/login' element={<LoginPage  />} />
      <Route path='/register' element={<RegisterPage />} />
    </Routes>
    </BrowserRouter>
    </>
  )
}

export default App
