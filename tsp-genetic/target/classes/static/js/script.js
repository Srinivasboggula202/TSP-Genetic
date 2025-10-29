/*
document.getElementById("tspForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const input = document.getElementById("cityInput").value.trim();
  if (!input) return alert("Please enter city coordinates!");

  const cities = input.split("\n").map((line, index) => {
    const [x, y] = line.split(",").map(Number);
    return { id: index, x, y };
  });

  const response = await fetch("/api/tsp/solve", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(cities),
  });

  const result = await response.json();
  document.getElementById("result").innerHTML = `
    <h3>Shortest Distance: ${result.distance.toFixed(2)}</h3>
    <p>Visiting Order: ${result.bestRoute.map(c => c.id + 1).join(" → ")}</p>
  `;

  animateRoute(result.bestRoute);
});

function animateRoute(route) {
  const canvas = document.getElementById("canvas");
  const ctx = canvas.getContext("2d");
  ctx.clearRect(0, 0, canvas.width, canvas.height);

  // Scale factor
  const scale = 50;
  const offset = 50;

  // Draw cities one by one with animation
  let index = 0;
  const drawCity = () => {
    if (index >= route.length) {
      setTimeout(() => animatePath(route), 500);
      return;
    }

    const city = route[index];
    const x = city.x * scale + offset;
    const y = canvas.height - (city.y * scale + offset);

    ctx.fillStyle = "red";
    ctx.beginPath();
    ctx.arc(x, y, 6, 0, Math.PI * 2);
    ctx.fill();
    ctx.fillText(`C${city.id + 1}`, x - 10, y - 10);
    index++;
    setTimeout(drawCity, 400);
  };
  drawCity();
}

function animatePath(route) {
  const canvas = document.getElementById("canvas");
  const ctx = canvas.getContext("2d");
  const scale = 50, offset = 50;
  let i = 0;

  const drawNext = () => {
    if (i >= route.length) {
      drawArrow(
        ctx,
        route[route.length - 1].x * scale + offset,
        canvas.height - (route[route.length - 1].y * scale + offset),
        route[0].x * scale + offset,
        canvas.height - (route[0].y * scale + offset)
      );
      return;
    }

    const from = route[i];
    const to = route[(i + 1) % route.length];

    drawArrow(
      ctx,
      from.x * scale + offset,
      canvas.height - (from.y * scale + offset),
      to.x * scale + offset,
      canvas.height - (to.y * scale + offset)
    );
    i++;
    setTimeout(drawNext, 500);
  };

  drawNext();
}

function drawArrow(ctx, fromx, fromy, tox, toy) {
  const headlen = 10;
  const angle = Math.atan2(toy - fromy, tox - fromx);

  ctx.strokeStyle = "blue";
  ctx.lineWidth = 2;
  ctx.beginPath();
  ctx.moveTo(fromx, fromy);
  ctx.lineTo(tox, toy);
  ctx.stroke();

  ctx.beginPath();
  ctx.moveTo(tox, toy);
  ctx.lineTo(tox - headlen * Math.cos(angle - Math.PI / 6), toy - headlen * Math.sin(angle - Math.PI / 6));
  ctx.lineTo(tox - headlen * Math.cos(angle + Math.PI / 6), toy - headlen * Math.sin(angle + Math.PI / 6));
  ctx.fillStyle = "blue";
  ctx.fill();
}
*/


const canvas = document.getElementById("canvas");
const ctx = canvas.getContext("2d");
const scale = 50;
const offset = 50;

// 🏙️ Generate Random Cities
document.getElementById("generateBtn").addEventListener("click", () => {
  const num = prompt("How many cities do you want to generate?", 6);
  if (!num || isNaN(num)) return;

  const cities = [];
  for (let i = 0; i < num; i++) {
    const x = (Math.random() * 10).toFixed(1);
    const y = (Math.random() * 10).toFixed(1);
    cities.push(`${x},${y}`);
  }

  document.getElementById("cityInput").value = cities.join("\n");
  drawCities(cities.map((c, i) => {
    const [x, y] = c.split(",").map(Number);
    return { id: i, x, y };
  }));
});

// 🚀 Solve TSP
document.getElementById("solveBtn").addEventListener("click", async () => {
  const input = document.getElementById("cityInput").value.trim();
  if (!input) return alert("Please enter or generate city coordinates!");

  const cities = input.split("\n").map((line, i) => {
    const [x, y] = line.split(",").map(Number);
    return { id: i, x, y };
  });

 /* const response = await fetch("http://localhost:8080/api/tsp/solve", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(cities),
  });

  const result = await response.json();
  document.getElementById("result").innerHTML = `
    🏁 <b>Shortest Distance:</b> ${result.distance.toFixed(2)}<br>
    🧭 <b>Visiting Order:</b> ${result.bestRoute.map(c => c.id + 1).join(" → ")}
  `;

  animateRoute(result.bestRoute);
  */
 
  // ✅ Safe API call with error handling
   try {
     const response = await fetch("/api/tsp/solve", {
       method: "POST",
       headers: { "Content-Type": "application/json" },
       body: JSON.stringify(cities),
     });

     if (!response.ok) {
       const text = await response.text();
       console.error("❌ Server error:", text);
       alert("Server error! Check console for details.");
       return;
     }

     const result = await response.json();
     console.log("✅ Backend result:", result);
	 
	 /*// ✅ Assign temporary IDs if backend doesn’t send them
	     const bestRoute = result.bestRoute.map((c, i) => ({
	       id: i,
	       x: c.x,
	       y: c.y
	     }));*/

     // Check the response structure
    if (!result.distance || !result.cities) {
       console.error("⚠️ Unexpected response:", result);
       alert("Unexpected data format from backend!");
       return;
     }

     document.getElementById("result").innerHTML = `
       🏁 <b>Shortest Distance:</b> ${result.distance.toFixed(2)}<br>
       🧭 <b>Visiting Order:</b> ${result.cities
         .map((_, i) => i + 1)
         .join(" → ")}
     `;
	 
	/* document.getElementById("result").innerHTML = `
	       🏁 <b>Shortest Distance:</b> ${result.distance.toFixed(2)}<br>
	       🧭 <b>Visiting Order:</b> ${bestRoute.map(c => c.id + 1).join(" → ")}
	     `;*/
	 
     animateRoute(result.cities);
   } catch (err) {
     console.error("❌ Fetch failed:", err);
     alert("Could not connect to backend! Check if Spring Boot is running.");
   }
  
});

// 🎨 Draw Cities
function drawCities(cities) {
  ctx.clearRect(0, 0, canvas.width, canvas.height);
  cities.forEach((city) => {
    const x = city.x * scale + offset;
    const y = canvas.height - (city.y * scale + offset);
    ctx.fillStyle = "red";
    ctx.beginPath();
    ctx.arc(x, y, 6, 0, Math.PI * 2);
    ctx.fill();
    ctx.fillText("🏙️" + (city.id + 1), x - 10, y - 10);
  });
}

// ✨ Animate Route with Arrows
function animateRoute(route) {
  ctx.clearRect(0, 0, canvas.width, canvas.height);
  drawCities(route);

  let i = 0;
  const drawStep = () => {
    if (i >= route.length) {
      drawArrow(route[route.length - 1], route[0], "blue");
      return;
    }

    drawArrow(route[i], route[(i + 1) % route.length], "blue");
    i++;
    setTimeout(drawStep, 400);
  };
  drawStep();
}

// 🡒 Draw Arrow Line
function drawArrow(from, to, color) {
  const fromX = from.x * scale + offset;
  const fromY = canvas.height - (from.y * scale + offset);
  const toX = to.x * scale + offset;
  const toY = canvas.height - (to.y * scale + offset);

  const headlen = 10;
  const angle = Math.atan2(toY - fromY, toX - fromX);

  ctx.strokeStyle = color;
  ctx.lineWidth = 3;
  ctx.beginPath();
  ctx.moveTo(fromX, fromY);
  ctx.lineTo(toX, toY);
  ctx.stroke();

  ctx.beginPath();
  ctx.moveTo(toX, toY);
  ctx.lineTo(toX - headlen * Math.cos(angle - Math.PI / 6), toY - headlen * Math.sin(angle - Math.PI / 6));
  ctx.lineTo(toX - headlen * Math.cos(angle + Math.PI / 6), toY - headlen * Math.sin(angle + Math.PI / 6));
  ctx.fillStyle = color;
  ctx.fill();
}

