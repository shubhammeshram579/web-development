let a = 10;
let b = 20;

let m = a + b;

console.log(m);

// basic to advance revision js

// topic to lern 

// what is javascript 
// varible , dtypes, operater, hoisting, conditional statement, loop , function , array, string , object


// varible
var book = "sciencefic"
let book2 = "genral"
const botel = "milton"

console.log(`this is the varible defide: ${book} and ${book2} and ${botel}`)

// datatypes premative and nonPremative datatypes

// premative
let num = 10;
let fnum = 20.50;
let intnum = 20;
let stdname = "shubham";
let isTrue = true;
// let simbole = ?
let isnull = null;
let isundefind = undefined;



// non premative (), {}, []

// array

let arr = [1,2,3,4,5]
let arr2 = ["shubham", "lx", "sujita", "parmanand"]
let arr3 = [[2,4,5], ["shubham","meshram","sujita"]]

console.log(arr)
console.log(arr2)
console.log(arr3[0])

// object 

let obj = {
    name: "shubham",
    age: 29,
    height: 5.4
}

let obj2 = {
    roll_no: 25,
    stdname: "shubham",
    subject: ["science","math","english"],
    marks:[56,70,50]
}

console.log(obj)
console.log(obj2)

// select object 
console.log(obj.name)
console.log(obj.age)

// update object 

obj.age = 28;

console.log(obj)


// function in js

// normal function 

function sum(a,b){
    return a + b;
}

let res = sum(10,20)
console.log(res);

// function type mostly used in js
// fist class function 
// highorder fun
// constructor fun 
// iffe function 
// arrow function 
// closer fun 
// curring fun 
// custom funtion 



// 3 operater in js

// arltmatic , comparizon , logical , assion 

// arthmatic + - * / %  ** ++ --

let x = 10;
let y = 30;
let s = x / y;

console.log(s)

let count = 1;
console.log(count++)

let arrtest = [1,2,3,7,5];

let count2 = 0;

for(let i = 0; i < arrtest.length; i++){
    // console.log(i);
    count2++
}

console.log(count2);

// comparizan op < > <= >= == === 

let ca = 10;
let cb = 30;

if(ca <= cb){
    console.log("cb greater then ca")
}else{
    console.log("ca greater then cb")
}

if(ca == cb){
    console.log("match")
}else{
    console.log("not match ")
}

if(ca === cb){
    console.log("match")
}else{
    console.log("not match ")
}

// assion operater += -= *= /=

let test1 = [2,4,5,6];
let total = 0;

for(let i = 0; i < test1.length; i++){
    total += test1[i];
}

console.log(total);

let factrialsum = 1;

for(let i = 0; i < test1.length; i++){
    factrialsum *= test1[i];
}

console.log(factrialsum)


// logical oprater  and or not && || !


let time  = 4;

if(time >= 5 && time <= 12){
    console.log("good morning")
}else if(time >= 12 && time <= 16){
    console.log("good afternoon")
}else if(time >= 16 && time <= 22){
    console.log("good evening")
}else{
    console.log("good night")
}


let user = "shubham";
let user2 = "sujita";

if(user == "shubham" || user2 == "sujita"){
    console.log("match")
}else{
    console.log("not match")
}

if(user != "shubham"){
    console.log("not match")
}else{
    console.log("match")
}


// 4. hoisting in js

// before declation varible you can execute top of line it call hoisting 
console.log(mouse)

var mouse // varible declation  

mouse = 20; // value insalation

console.log(mouse)



// condition statement 

// if else , else if 
// tentery op
// logical

// tentery op 

let mobile = "moto";

let istruea = mobile == "moto" ? "match" : "not match";

console.log(istruea)


// 5. loop

// for, while,do while, foreach, for in , off


// print range of 1 to 10 numbers using for loop

// for(let i= 1; i <= 10; i++){
//     console.log(i)
// }

// print reverse number like 10 to 1;

// for(let i = 10; i >= 1; i--){
//     console.log(i)
// }

// using while loop print num 1 to 10

// let range = 1;
// while(range <= 10){
//     console.log(range)
//     range += 1;
// }

let arttest2 = [20,40,50,90];

// arttest2.forEach((i) => {
//     console.log(i)
// });


let obj5 = {
    name:"shubham",
    age:29
}

for(let i in obj5){
    console.log(obj5[i])
}

// console.log(Object.keys(obj5))
// console.log(Object.values(obj5))

for(let i of arttest2){
    console.log(i)
}








