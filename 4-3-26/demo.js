const hp=require('http');
const port=4001;

const server=hp.createServer((req,res)=>{
   res.setHeader('Content-Type','text/html');//type of content used as response
   if(req.url==='/home'){
       res.write("<h1 style='color:blue;align:center'>Welcome to Home page</h1>");//to display response to client
       res.write("<h2>After updation</h2>");
       res.end();
   }
   else if(req.url==='/login'){
       res.write("<h1 style='color:green'>Welcome to Login page</h1>");
       res.end();
   }else{
       res.write("<h1 style='color:red'>Default page</h1>");
       res.end();
   }
   
});

server.listen(port,()=>{console.log("Server Started at port.."+port);});