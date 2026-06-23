const ht=require('http');
const fs=require('fs');

const port=6000;

const server=ht.createServer((req,res)=>{
    res.setHeader('Content-Type','application/json');
    let product = JSON.parse(fs.readFileSync("Products.json", "UTF-8"));
    if(req.url==='/' && req.method==="GET"){
      res.end(JSON.stringify({'message':'Welcome to REST server'}));
    }if(req.url==='/products' && req.method==="GET"){
        res.end(JSON.stringify(product));
    }
    if(req.method==="POST"){
        let body="";
        req.on("data",(chunk)=>{
            body=body+chunk;
        });
        req.on("end",()=>{
            newproduct=JSON.parse(body);
            product.push(newproduct);
            fs.writeFileSync("Products.json",JSON.stringify(product));
            res.end(JSON.stringify(product));
        })
    }
});
server.listen(port,()=>{
    console.log(`Server started at port :${port}`);
});