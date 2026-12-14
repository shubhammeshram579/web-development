import {TaskAssion} from "../models/taskassinment.model.js"
import { ApiError } from "../utils/apiError.js";
import { ApiResponse } from "../utils/apiResponse.js";
import { asyncHandler } from "../utils/asyncHandler.js";




const CreateTaskforEmprolye =  asyncHandler(async (req,res) => {

    try {

        const {task} = req.body;

        console.log(task)

        if(!task){
            throw new ApiError(400, "all filed is required")
        }

        const ExistedTask = await TaskAssion.findOne({task:task})

        if(ExistedTask){
            throw new ApiError(400, "this task allready available")
        }

        const createTask = await TaskAssion.create(
            {
             task:task,
             role:req.user?._id
            }
        )

        if(!createTask){
            throw new ApiError(400, "task is not created")
        }



        return res.status(201).json(
            new ApiResponse(200, createTask , "succes")
        )
        
    } catch (error) {
        throw new ApiError(400, "sonthing api error", error.message)
        
    }
})



const getAllTask =  asyncHandler(async (req,res) => {

    try {

        const taskList = await TaskAssion.find({})

        if(!taskList){
            throw new ApiError(400, "task is not available")
        }

        return res.status(201).json(
            new ApiResponse(200, taskList , "succes")
        )
        
    } catch (error) {
        throw new ApiError(400, "sonthing api error", error.message)
        
    }
})



const getTaskbyid =  asyncHandler(async (req,res) => {

    try {

        const taskId = req.params._id;

        const task = await TaskAssion.findById(taskId)

        if(!task){
            throw new ApiError(400, "task is not available")
        }

        return res.status(201).json(
            new ApiResponse(200, taskList , "succes")
        )
        
    } catch (error) {
        throw new ApiError(400, "sonthing api error", error.message)
        
    }
})


const updateTask =  asyncHandler(async (req,res) => {

    try {

        const {task, taskId} = req.body;

        console.log(task, taskId)

        const updatetask = await TaskAssion.findByIdAndUpdate(
            taskId,
          {
            $set:{
                task:task
            }
          },{new:true}
        )

        if(!updatetask){
            throw new ApiError(400, "task is not available")
        }

        return res.status(201).json(
            new ApiResponse(200, updatetask , "succes")
        )
        
    } catch (error) {
        throw new ApiError(400, "sonthing api error", error.message)
        
    }
})



const deleteTaskbyid =  asyncHandler(async (req,res) => {

    try {

        const {taskId} = req.body;

        const task = await TaskAssion.findByIdAndDelete(taskId)

        if(!task){
            throw new ApiError(400, "task not deleted")
        }

        return res.status(201).json(
            new ApiResponse(200, task , "task deleted")
        )
        
    } catch (error) {
        throw new ApiError(400, "sonthing api error", error.message)
        
    }
})


export {CreateTaskforEmprolye, getAllTask,getTaskbyid,updateTask,deleteTaskbyid}