const express = require("express");

const app = express();
app.use(express.json());

// Sample Data
let courses = [
  {
    id: 1,
    name: "Web Development",
    duration: "3 Months",
    fee: 15000
  },
  {
    id: 2,
    name: "Python Programming",
    duration: "3 Months",
    fee: 12000
  }
];


// CREATE
app.post("/courses", (req, res) => {
  const newCourse = {
    id: courses.length + 1,
    ...req.body
  };

  courses.push(newCourse);

  res.status(201).json({
    message: "Course created successfully",
    data: newCourse
  });
});


// READ ALL
app.get("/courses", (req, res) => {
  res.json(courses);
});


// READ ONE
app.get("/courses/:id", (req, res) => {

  const id = parseInt(req.params.id);

  const course = courses.find(c => c.id === id);

  if (!course) {
    return res.status(404).json({
      message: "Course not found"
    });
  }

  res.json(course);
});


// UPDATE
app.put("/courses/:id", (req, res) => {

  const id = parseInt(req.params.id);

  const course = courses.find(c => c.id === id);

  if (!course) {
    return res.status(404).json({
      message: "Course not found"
    });
  }

  course.name = req.body.name || course.name;
  course.duration = req.body.duration || course.duration;
  course.fee = req.body.fee || course.fee;

  res.json({
    message: "Course updated successfully",
    data: course
  });
});


// DELETE
app.delete("/courses/:id", (req, res) => {

  const id = parseInt(req.params.id);

  const index = courses.findIndex(c => c.id === id);

  if (index === -1) {
    return res.status(404).json({
      message: "Course not found"
    });
  }

  const deletedCourse = courses.splice(index, 1);

  res.json({
    message: "Course deleted successfully",
    data: deletedCourse[0]
  });
});


app.listen(3000, () => {
  console.log("Server running on port 3000");
});