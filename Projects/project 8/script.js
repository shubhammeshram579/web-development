let a = "hello"

console.log(a);


let btn  = document.querySelector(".herbtn")
let addimagepad = document.querySelector(".heroimage")

let u = 0;
btn.addEventListener("click", () => {
    addimagepad.style.padding = "100px"
    u = 1

})

btn.addEventListener("click", () => {
    addimagepad.style.padding = "0px"
    u = 0
})