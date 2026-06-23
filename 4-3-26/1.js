const ht=require('http');
const fs=require('fs');
const port=4020;
const server=ht.createServer((req,res)=>{
    res.setHeader('Content-Type','text/html');
    fs.readFile("1.txt","UTF-8",(err,data)=>{
        if(err){
            res.end("<h1>ERROR</h1>");
            return;
        }
        res.write("<h2>File content from server:"+data+"</h2>");
        res.end();
    });
});

server.listen(port,function(){
  console.log(`Server started at port:${port}`);
});