const student = {
    name: "John Doe",
    age: 22,
    courses: ["Math", "Physics", "Computer-Science"],
    address:{city: "New York", zip: 10001}
}
console.log(student.name)
console.log(student.courses[1])
console.log(student.address.zip);
student.age = 23;
console.log(student.age);
student.GPA = 3.8;
console.log(student)

function getDetails(){
    return "John Doe is 23 years old and has a GPA of 3.8";
}
console.log(getDetails())

let balance = 500;
function deposit(amount){
    balance += amount;
    return balance;
}
function withdraw(amount){
    if(amount > balance){
        return "Insufficient Balance";
    }
    else{
        balance -= amount;
    }
    return balance;
}
const bankAccount = {
    owner: "Alice",
    balance: 500,
    deposit: deposit(200),
    withdraw: withdraw(1000),
}
console.log(bankAccount)

const inventory = {
    apple: 10,
    banana: 5,
    orange: 8,
    mango: 12
}
for(const value of Object.entries(inventory)){
    console.log(value);
}

let count = 0
 for(const value of Object.values(inventory)){
    count += value;
}
 console.log(count);


 const company = {
     name: "TechCorp",
     location: "San Francisco",
     employee: [
         {name: "Fola", ID: 234, department: "Engineering"},
         {name: "David", ID: 224, department: "HR"},
         {name: "Iyin", ID: 225, department: "Marking"},
         {name: "DEO", ID: 229, department: "Engineering"}
     ]
 }
 console.log(company.employee[1]);
 console.log(company.name,company.location);

 for(const value of Object.values(company.employee)){
     console.log(value.name, ": ", value.department);
 }

 const products = [
     {id: 1, name: "Laptop", price: 1200},
     {id: 2, name: "Phone", price: 800},
     {id: 3, name: "Tablet", price: 500},
     {id: 4, name: "Desktop", price: 700}
 ];

 function findExpensiveProducts(products, threshold){
     if(products >= threshold){
         return products;
     }
 }