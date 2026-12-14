import express from "express";

import {CreateTaskforEmprolye, getAllTask,getTaskbyid,updateTask,deleteTaskbyid} from "../controllers/taskassin.controller.js"

const router = express.Router();

router.post("/create", CreateTaskforEmprolye)
router.get("/", getAllTask)
router.get("/:taskId", getTaskbyid)
router.put("/update", updateTask)
router.delete("/", deleteTaskbyid)

export default router



