import { useEffect, useState } from "react";

import supabase from "./supabase";
import "./Style.css";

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

function App() {
  const [showform, setShowForm] = useState(false);
  const [facts, setFact] = useState([]);
  const [amLoading, setLoading] = useState(false);
  const [error, setError] = useState(false);
  const [getCategory, setGetCategory] = useState("all");

  useEffect(
    function () {
      setLoading(true);

      async function getFacts() {
        let query = supabase.from("Facts").select("*");

        if (getCategory != "all") {
          query = query.eq("category", getCategory);
        }

        const { data: Factsarr, error } = await query
          .order("votesInteresting", { ascending: false })
          .limit(1000);
        if (!error) setFact(Factsarr);
        else {
          alert("There was error fetching data");

          setError(true);
        }
        setLoading(false);
      }

      getFacts();
    },
    [getCategory]
  );

  return (
    <>
      <Header showform={showform} setShowForm={setShowForm} />
      {showform ? (
        <NewFactForm setFact={setFact} setShowForm={setShowForm} />
      ) : null}
      <main className="main">
        <CategoryFilter setGetCategory={setGetCategory} />
        {amLoading ? (
          <Loader />
        ) : error ? (
          <Error />
        ) : (
          <FactList facts={facts} setFact={setFact} />
        )}

        {/* <Counter /> */}
      </main>
    </>
  );
}
function Error() {
  return (
    <p className="Error">
      Its not you, its us.💀 <br /> Will be back soon 👒 <br />
      *one piece song plays*
    </p>
  );
}
function Loader() {
  return <p className="loader">get a meal while we load a lil 😌...</p>;
}
function Header({ showform, setShowForm }) {
  return (
    <header className="header">
      <div className="logo">
        <img src="logo.png" height="68" width="68" alt="Logo" />
        <h1>Today I learned!!!</h1>
      </div>
      <button
        className="btn btn-Large btnOpen"
        onClick={() => setShowForm((show) => !show)}
      >
        {showform ? "Close" : "Share a fact"}
      </button>
    </header>
  );
}

function NewFactForm({ setFact, setShowForm }) {
  const [text, setText] = useState("");
  const [source, setSource] = useState("http://www.example.com");
  const [category, setCategory] = useState("");
  const [factUpload, setFactUpload] = useState(false);

  function isValidHttpUrl(string) {
    let url;

    try {
      url = new URL(string);
    } catch (_) {
      return false;
    }

    return url.protocol === "http:" || url.protocol === "https:";
  }
  //1 stop reloading

  async function Handlesubmit(e) {
    e.preventDefault();
    console.log(text, source, category);

    //2.Validate if the data is ok
    if (text && isValidHttpUrl(source) && category) {
      //   //3.create new fact object
      //   const newFact = {
      //     id: Math.round(Math.random() * 100000),
      //     text: text,
      //     source: source,
      //     category: category,
      //     votesInteresting: 0,
      //     votesMindblowing: 0,
      //     votesFalse: 0,
      //     createdIn: new Date().getFullYear(),
      //   };
      //3. update to supabase and receive object
      setFactUpload(true);
      const { data: newFact, error } = await supabase
        .from("Facts")
        .insert([{ text, source, category }])
        .select();
      console.log(newFact);
      //4.insert into the form, state
      if (!error) setFact((facts) => [newFact[0], ...facts]);
      setFactUpload(false);

      //5. reset input
      setText("");
      setSource("");
      setCategory("");
      //6. close form
      setShowForm(false);
    }
  }
  const l = 200;
  return (
    <form className="factF" onSubmit={Handlesubmit}>
      <input
        type="text"
        placeholder="Share the fact here"
        value={text}
        onChange={(e) => {
          const input = e.target.value;
          if (input.length <= 200) {
            setText(input);
          } else {
            alert("Character limit exceeded (max 200)");
          }
        }}
      />

      <span>{200 - text.length}</span>
      <input
        type="text"
        placeholder="Trustworthy Source"
        value={source}
        onChange={(e) => setSource(e.target.value)}
        disabled={factUpload}
      />
      <select
        value={category}
        onChange={(e) => setCategory(e.target.value)}
        disabled={factUpload}
      >
        <option>Choose Categoy</option>
        {CATEGORIES.map((x) => (
          <option key={x.name} value={x.name}>
            {x.name.toUpperCase()}
          </option>
        ))}
      </select>
      <button className="btn btn-Large" disabled={factUpload}>
        Post
      </button>
    </form>
  );
}
// function Counter() {
// const [count, setCount] = useState(1);

// return (
//   <div>
//     <span style={{ fontSize: "40px" }}>{count}</span>
//     <button
//       className="btn btn-Large"
//       onClick={() => setCount((count) => count + 1)}
//     >
//       pressure release
//     </button>
//   </div>
// );
// }
function CategoryFilter({ setGetCategory }) {
  return (
    <aside>
      <ul>
        <li className="btnlist">
          <button className="btn btn-all" onClick={() => setGetCategory("all")}>
            All
          </button>
        </li>
        {CATEGORIES.map((x) => (
          <li key={x.name} className="btnlist">
            <button
              className="btn btn-ctgy"
              style={{ backgroundColor: x.color }}
              onClick={() => setGetCategory(x.name)}
            >
              {x.name}
            </button>
          </li>
        ))}
      </ul>
    </aside>
  );
}

function FactList({ facts, setFact }) {
  if (facts.length === 0)
    return (
      <p className="Error">
        No facts yet for this category. Be the first one 😌👌
      </p>
    );
  return (
    <section>
      <ul className="factlist">
        {facts.map((fact) => (
          <Fact key={fact.id} fact={fact} setFact={setFact} />
        ))}
      </ul>
    </section>
  );
}

function Fact({ fact, setFact }) {
  const [isupdatng, seisupdating] = useState(false);
  const isDisputed =
    fact.votesInteresting + fact.votesMindblowing < fact.votesFalse;

  async function Votehandler(columname) {
    const { data: updatedF, error } = await supabase
      .from("Facts")
      .update({ [columname]: fact[columname] + 1 })
      .eq("id", fact.id)
      .select();

    if (!error) {
      seisupdating(true);
      setFact((facts) =>
        facts.map((f) => (f.id === fact.id ? updatedF[0] : f))
      );
    }
    seisupdating(false);
  }

  return (
    <li className="fact">
      <p>
        {isDisputed ? <span className="disputed">[💀DISPUTED] </span> : null}
        {fact.text}
        <a className="source" href={fact.source} target="_blank">
          (source)
        </a>
      </p>
      <span
        className="tag"
        style={{
          backgroundColor: CATEGORIES.find((x) => x.name === fact.category)
            .color,
        }}
      >
        {fact.category}
      </span>
      <div className="vote">
        <button onClick={() => Votehandler("votesInteresting")}>
          👍{fact.votesInteresting}
        </button>
        <button onClick={() => Votehandler("votesMindblowing")}>
          🤯{fact.votesMindblowing}
        </button>
        <button onClick={() => Votehandler("votesFalse")}>
          ⛔️{fact.votesFalse}
        </button>
      </div>
    </li>
  );
}
export default App;
