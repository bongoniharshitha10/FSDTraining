const fs = require("fs");

const filePath = "student.json";

// READ Data
function getStudents() {
    const data = fs.readFileSync(filePath, "utf8");
    return JSON.parse(data);
}

// WRITE Data
function saveStudents(students) {
    fs.writeFileSync(filePath, JSON.stringify(students, null, 2));
}

// CREATE Student
function addStudent(id, name, course) {
    const students = getStudents();

    students.push({
        id,
        name,
        course
    });

    saveStudents(students);
    console.log("Student Added Successfully");
}

// READ Students
function viewStudents() {
    const students = getStudents();
    console.log(students);
}

// UPDATE Student
function updateStudent(id, newName, newCourse) {
    const students = getStudents();

    const student = students.find(s => s.id === id);

    if (!student) {
        console.log("Student Not Found");
        return;
    }

    student.name = newName;
    student.course = newCourse;

    saveStudents(students);
    console.log("Student Updated Successfully");
}

// DELETE Student
function deleteStudent(id) {
    let students = getStudents();

    const filteredStudents = students.filter(
        student => student.id !== id
    );

    saveStudents(filteredStudents);
    console.log("Student Deleted Successfully");
}

// ===== Test CRUD Operations =====

// CREATE
addStudent(2, "Rahul", "ECE");

// READ
viewStudents();

// UPDATE
updateStudent(2, "Rahul Kumar", "AI & DS");

// DELETE
deleteStudent(2);

// READ Again
viewStudents();