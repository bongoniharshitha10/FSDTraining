let name="Kavya";
let age=30;
function login(){
    return "Login is successful";
}
function logout(){
    return "Logout is successful";
}
function display(){
    console.log("Name="+name);
    console.log("Age="+age);
}
module.exports={
    name,
    age,
    login,
    logout,
    display,
};