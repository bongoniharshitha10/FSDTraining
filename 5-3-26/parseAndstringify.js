let st='{"name":"cvr" ,"age":30}';
console.log(typeof st);

let ob=JSON.parse(st);
console.log(typeof ob);
console.log(ob.name);

let eob={
    "id":101,
    "name":"cvr",
    "dept":"cse"
}

console.log(typeof eob);
let est=JSON.stringify(eob);
console.log(typeof est);
console.log(est);