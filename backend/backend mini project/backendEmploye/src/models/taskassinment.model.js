import mongoose from "mongoose";



const taskassinSchema = new mongoose.Schema({

    task:{
        type: String,
        required: true
    },
    role: {
        type: mongoose.Schema.Types.ObjectId,
        ref: "Employees"
    },
    createdAt: {
        type: Date,
        default: Date.now
    }

},{timestamps:true}
)


export const TaskAssion = mongoose.model("TaskAssion",taskassinSchema)