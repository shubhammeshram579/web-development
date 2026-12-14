import express from "express";
import {empRegister,empLogin,emplogout,Currentemp} from "../controllers/employee.controller.js"

const router = express.Router();

router.post("/register",empRegister)
router.post("/login",empLogin)
router.post("/logout",emplogout)
router.get("/",Currentemp)


export default router