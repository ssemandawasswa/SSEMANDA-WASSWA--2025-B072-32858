
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ShopTotal Calculator</title>
    <link rel="stylesheet" href="wasswa.java">
</head>

<body>
    <div class="container">
        <h1>SSEMANDA WASSWA BUSINESS PROJECT</h1>

        <label for="eggs">Quantity of eggs (500 UGX each):</label>
        <input type="number" id="eggs" placeholder="Enter quantity">

        <label for="milk">Quantity of Milk (2,500 UGX ):</label>
        <input type="number" id="milk" placeholder="Enter quantity">

        <label for="bread">Quantity of bread (3,000 UGX ):</label>
        <input type="number" id="eggs" placeholder="Enter quantity">

        <button onclick="calculateTotal()">Calculate Total</button>

        <h2 id="result"></h2>
    </div>

    <script>
        function calculateTotal() {
            let eggs = document.getElementById("eggs").value;
            let milk = document.getElementById("milk").value;
            let bread = document.getElementById("bread").value;

            if (eggs === "" || milk === "" || bread === "") {
                document.getElementById("result").innerHTML = "❗ Please fill in all fields.";
                return;
            }

            if (eggs < 0 || milk < 0 || bread < 0) {
                document.getElementById("result").innerHTML = "❗ Quantities cannot be negative.";
                return;
            }

            if (isNaN(eggs) || isNaN(milk) || isNaN(bread)) {
                document.getElementById("result").innerHTML ="❗ Please enter valid numbers.";
                return;
            }
            eggs  = Number (eggs);
            milk  = Number  (milk);
            bread = number  (bread);

           const eggPrice = 500;
           const milkPrice = 2500;
           const breadPrice = 3000;
            
           const total = eggs * eggsPrice + milk * milkPrice + bread * breadPrice;

            document.getElementById("result").innerHTML =
                "💰 Total Amount: <strong>" + total.toLocaleString() + " UGX</strong>";
        }
    </script>
</body>
</html>
o detect text files and perform LF normalization
* text=auto
