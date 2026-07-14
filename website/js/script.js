function login(){

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    if(username === "admin" && password === "admin123"){

        window.location.href = "index.html";

    }else{

        document.getElementById("error").innerHTML =
        "Invalid Username or Password";

    }

}
function addToCart(product,price){

localStorage.setItem("product",product);

localStorage.setItem("price",price);

alert(product + " Added To Cart");

}
function addToCart(product, price) {

    localStorage.setItem("product", product);
    localStorage.setItem("price", price);

    alert(product + " Added Successfully!");

}
function loadCart(){

    let product = localStorage.getItem("product");
    let price = localStorage.getItem("price");

    if(product){

        document.getElementById("productName").innerHTML =
        "Product : " + product;

        document.getElementById("productPrice").innerHTML =
        "Price : ₹" + price;

        document.getElementById("totalPrice").innerHTML =
        "Total : ₹" + price;

    }

}

function checkout(){

    window.location.href = "checkout.html";

}
window.onload=function(){

    if(document.getElementById("productName")){

        loadCart();

    }

}
function continueShopping(){

localStorage.clear();

window.location.href="products.html";

}