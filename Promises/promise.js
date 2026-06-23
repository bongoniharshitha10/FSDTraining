const promise = new Promise((resolve, reject) => {
    setTimeout(() => {
        resolve("Data loaded after 2 seconds");
    }, 2000);
});

promise.then((message) => {
    console.log(message);
});