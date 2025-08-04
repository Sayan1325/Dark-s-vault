const CATEGORIES = [
  { name: "technology", color: "#3b82f6" },
  { name: "science", color: "#16a34a" },
  { name: "finance", color: "#ef4444" },
  { name: "society", color: "#eab308" },
  { name: "entertainment", color: "#db2777" },
  { name: "health", color: "#14b8a6" },
  { name: "history", color: "#f97316" },
  { name: "news", color: "#8b5cf6" },
];

console.log(CATEGORIES.find((x) => x.name === "society").color);
console.log(CATEGORIES[0].color);
// const justname = CATEGORIES.map((x) => x.name);
// console.log(justname);

const initialFacts = [
  {
    id: 1,
    text: "React is being developed by Meta (formerly facebook)",
    source: "https://opensource.fb.com/",
    category: "technology",
    votesInteresting: 24,
    votesMindblowing: 9,
    votesFalse: 4,
    createdIn: 2021,
  },
  {
    id: 2,
    text: "Millennial dads spend 3 times as much time with their kids than their fathers spent with them. In 1982, 43% of fathers had never changed a diaper. Today, that number is down to 3%",
    source:
      "https://www.mother.ly/parenting/millennial-dads-spend-more-time-with-their-kids",
    category: "society",
    votesInteresting: 11,
    votesMindblowing: 2,
    votesFalse: 0,
    createdIn: 2019,
  },
  {
    id: 3,
    text: "Lisbon is the capital of Portugal",
    source: "https://en.wikipedia.org/wiki/Lisbon",
    category: "society",
    votesInteresting: 8,
    votesMindblowing: 3,
    votesFalse: 1,
    createdIn: 2015,
  },
];
const btn = document.querySelector(".btnOpen");
const form = document.querySelector(".factF");
const factList = document.querySelector(".factlist");

console.dir(btn);

btn.addEventListener("click", () => (factList.innerHTML = ""));
factList.innerHTML = "";

// const tdate = initialFacts.map(
//   (x) =>
//     `<li class="fact"><p>${x.text} <a class="source" href="${x.source}"> (source)</a></p><span class="tag" style="background-color: #3b82f6"
//                 >${x.category}</span><div class="vote">
//                 <button>👍${x.votesInteresting}</button>
//                 <button>🤯${x.votesMindblowing}</button>
//                 <button>⛔️${x.votesFalse}</button>
//               </div>
//               <h3>${x.createdIn}</h3></li>`
// );
// tdate.forEach(function (item) {
//   factList.insertAdjacentHTML("afterbegin", item);
// });
load();
let dataarr;
async function load() {
  //Supabase call api
  const f = await fetch(
    "https://okzdcxaaajvvelupyvio.supabase.co/rest/v1/Facts",
    {
      headers: {
        apikey:
          "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im9remRjeGFhYWp2dmVsdXB5dmlvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTI0OTkwMTMsImV4cCI6MjA2ODA3NTAxM30.2TgRZJzqj2tfZ0xkV82Y4ilYMvr2wMzueSifD2N6yY4",
        authorization:
          "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im9remRjeGFhYWp2dmVsdXB5dmlvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTI0OTkwMTMsImV4cCI6MjA2ODA3NTAxM30.2TgRZJzqj2tfZ0xkV82Y4ilYMvr2wMzueSifD2N6yY4",
      },
    }
  );

  const data = await f.json();

  createhtml(data);
}

function createhtml(dataarray) {
  const tdate = dataarray.map(
    (x) => `<li class="fact"><p>${x.text} <a class="source" href="${
      x.source
    }"> (source)</a></p><span class="tag" style="background-color: ${
      CATEGORIES.find((m) => m.name === x.Category).color
    }"
                >${x.Category}</span><div class="vote">
                <button>👍${x.votesInteresting}</button>
                <button>🤯${x.votesMindblowing}</button>
                <button>⛔️${x.votesFalse}</button>
              </div>
              <h3>${x["created At"].toUpperCase()}</h3></li>`
  );

  const html = tdate.join(" ");

  factList.insertAdjacentHTML("afterbegin", html);
}

console.log([5, -5, 8, 7, 9, 6].filter((x) => x > 5));
console.log([5, -5, 8, 7, 9, 6].find((x) => x > 5));
// factList.insertAdjacentHTML("afterbegin", "<li>Jonas<li>");
// btn.addEventListener("click", function () {
//   if (form.classList.contains("hidden")) {
//     form.classList.remove("hidden");
//     btn.textContent = "Close";
//   } else {
//     form.classList.add("hidden");
//     btn.textContent = "Share a fact";
//   }
// });

// const dte = new Date().getDate();
// let count = 24;

//  const ex = (year) =>
//   new Date().getFullYear() - year > 0
//     ? new Date().getFullYear() - year
//     : `Date must be less than ${new Date().getFullYear()}`;

// console.log(ex(20));
// let count2 = 20;
// let a = true;
// const like = document.querySelector(".vote button");
// like.addEventListener("click", function () {
//   if (a === true) {
//     like.textContent = "👍" + ++count;
//     like.computedStyleMap.Color = " #45556f";
//     a = false;
//   } else {
//     like.textContent = "👍" + --count;
//     a = true;
//   }
// });

//falesy values: 0,'', null, undefined
// const s = `the current count is:${count} and today is ${new Date().getDate()}, so the luck is ${
//   dte > count2 ? "good." : "bad."
// }`;
// console.log(s);

// const ar = ["Kolkata is the capital of West Bengal", 1990, true];
// const [fact, createdIn, check] = ar;
// console.log(fact);
// const n = [...ar, "society calls me"];
// console.log(n);

// const fctobj = {
//   text: "Kolkata is the capital of West Bengal",
//   date: 1990,
//   check: true,
//   mix: function () {
//     return `This date, ${
//       this.date
//     } is important ad it is for ${this.text.toUpperCase()} indeed`;
//   },
// };
// console.log(fctobj.mix());
// console.log(fctobj["check"]);
// const { category, date } = fctobj;

// [1, 5, 9, 3, 7].forEach(function (x) {
//   console.log(x);
// });
// const x10 = [1, 5, 9, 3, 7].map(function (x) {
//   return x * 10;
// });

// const x10 = [1, 5, 9, 3, 7].map((x) => x * 10);
// console.log(x10);

// const CATEGORIES = [
//   { name: "technology", color: "#3b82f6" },
//   { name: "science", color: "#16a34a" },
//   { name: "finance", color: "#ef4444" },
//   { name: "society", color: "#eab308" },
//   { name: "entertainment", color: "#db2777" },
//   { name: "health", color: "#14b8a6" },
//   { name: "history", color: "#f97316" },
//   { name: "news", color: "#8b5cf6" },
// ];

// const justname = CATEGORIES.map((x) => x.name);
// console.log(justname);

// const initialFacts = [
//   {
//     id: 1,
//     text: "React is being developed by Meta (formerly facebook)",
//     source: "https://opensource.fb.com/",
//     category: "technology",
//     votesInteresting: 24,
//     votesMindblowing: 9,
//     votesFalse: 4,
//     createdIn: 2021,
//   },
//   {
//     id: 2,
//     text: "Millennial dads spend 3 times as much time with their kids than their fathers spent with them. In 1982, 43% of fathers had never changed a diaper. Today, that number is down to 3%",
//     source:
//       "https://www.mother.ly/parenting/millennial-dads-spend-more-time-with-their-kids",
//     category: "society",
//     votesInteresting: 11,
//     votesMindblowing: 2,
//     votesFalse: 0,
//     createdIn: 2019,
//   },
//   {
//     id: 3,
//     text: "Lisbon is the capital of Portugal",
//     source: "https://en.wikipedia.org/wiki/Lisbon",
//     category: "society",
//     votesInteresting: 8,
//     votesMindblowing: 3,
//     votesFalse: 1,
//     createdIn: 2015,
//   },
// ];

// const tdate = initialFacts.map((x) => ex(x.createdIn));
// console.log(tdate);
// console.log(tdate.join("💀"));
