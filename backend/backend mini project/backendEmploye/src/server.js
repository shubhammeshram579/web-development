import express from "express"
import dotenv from "dotenv"
import {dbConnect} from "../src/config/dbConnect.js"
import employeeRoter from "../src/routers/employee.router.js"
import taskassinRouter  from "../src/routers/taskassin.router.js"
import cors from "cors"

const app = express()

dotenv.config()


// Adds headers: Access-Control-Allow-Origin: *
// app.use(cors())


dbConnect()

app.use(cors({
  origin: "http://localhost:5173",
  credentials: true
}));


app.use(express.json({limit: "16kb"}))
app.use(express.urlencoded({extended:true,limit:"16kb"}))
app.use(express.static("public"))

app.get("/health", (req, res) => {
    try {
        res.send("hello shubham")
    } catch (error) {
        console.log("server error", error)  
    }

})




app.use("/api/employees", employeeRoter)
app.use("/api/taskassion", taskassinRouter)

const PORT = process.env.PORT || 4000

app.listen(PORT , () => {console.log(`server runing on ${PORT}`)} )