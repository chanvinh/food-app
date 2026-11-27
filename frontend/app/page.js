"use client";

import { useEffect, useState } from "react";

const API = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080";
// DB stores paths relative to the backend ("/images/pho.jpg"); full URLs pass through unchanged
const imgSrc = (url) => (url?.startsWith("/") ? API + url : url);

export default function Home() {
  const [search, setSearch] = useState("");
  const [foods, setFoods] = useState([]);
  const [error, setError] = useState(null);
  const [selected, setSelected] = useState(null);
  const [index, setIndex] = useState(0);
  // wrap around at both ends
  const go = (step) => setIndex((i) => (i + step + foods.length) % foods.length);
  const current = foods[index];

  useEffect(() => {
    const ctrl = new AbortController();
    // debounce typing
    const t = setTimeout(() => {
      fetch(`${API}/api/foods?search=${encodeURIComponent(search)}`, { signal: ctrl.signal })
        .then((r) => (r.ok ? r.json() : Promise.reject(new Error(`HTTP ${r.status}`))))
        .then((data) => {
          setFoods(data);
          setIndex(0);
          setError(null);
        })
        .catch((e) => {
          if (e.name !== "AbortError") setError("Không tải được dữ liệu. Backend đã chạy chưa?");
        });
    }, 250);
    return () => {
      clearTimeout(t);
      ctrl.abort();
    };
  }, [search]);

  return (
    <main className="flex h-screen w-screen flex-col overflow-hidden">
      <header className="shrink-0 border-b border-amber-200 bg-white/80 px-4 py-3 backdrop-blur">
        <input
          type="search"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          placeholder="Tìm món ăn..."
          aria-label="Tìm món ăn theo tên"
          className="mx-auto block w-full max-w-xl rounded-full border border-amber-300 px-5 py-2.5 outline-none focus:ring-2 focus:ring-amber-400"
        />
      </header>

      <section className="flex min-h-0 flex-1 items-center justify-center">
        {error && <p className="text-center text-red-600">{error}</p>}
        {!error && !current && <p className="text-center text-stone-500">Không có món nào.</p>}
        {!error && current && (
          <>
            <Peek side="left" food={foods.length > 1 ? foods[(index - 1 + foods.length) % foods.length] : null} onClick={() => go(-1)} />
            <div className="flex h-full w-[80vw] flex-col items-center justify-center gap-3">
              <FoodCircle key={current.id} food={current} onClick={() => setSelected(current)} />
              <p className="text-sm text-stone-500">
                {index + 1} / {foods.length}
              </p>
            </div>
            <Peek side="right" food={foods.length > 1 ? foods[(index + 1) % foods.length] : null} onClick={() => go(1)} />
          </>
        )}
      </section>

      {selected && <FoodModal food={selected} onClose={() => setSelected(null)} />}
    </main>
  );
}

// 10vw strip at the screen edge showing the inner edge of the prev/next dish; click to navigate
function Peek({ side, food, onClick }) {
  if (!food) return <div className="h-full w-[10vw] shrink-0" />;
  const left = side === "left";
  return (
    <button
      onClick={onClick}
      aria-label={`${left ? "Món trước" : "Món kế tiếp"}: ${food.name}`}
      className="group relative h-full w-[10vw] shrink-0 overflow-hidden"
    >
      <img
        src={imgSrc(food.imageUrl)}
        alt=""
        className={`absolute top-1/2 aspect-square w-[min(50vw,55vh)] max-w-none -translate-y-1/2 rounded-full object-cover opacity-50 shadow-lg transition-opacity group-hover:opacity-90 ${
          left ? "right-0" : "left-0"
        }`}
      />
      <span className="absolute top-1/2 flex h-10 w-10 -translate-x-1/2 -translate-y-1/2 items-center justify-center rounded-full bg-white/90 text-2xl text-amber-700 shadow-md left-1/2">
        {left ? "‹" : "›"}
      </span>
    </button>
  );
}

function FoodCircle({ food, onClick }) {
  const r = 108; // banner radius inside a 240x240 viewBox
  const circumference = 2 * Math.PI * r;
  const arc = circumference * 0.62; // banner covers ~62% of the ring
  const pathId = `arc-${food.id}`;

  return (
    <button
      onClick={onClick}
      aria-label={`Xem chi tiết ${food.name}`}
      className="group relative aspect-square w-[min(75vw,75vh)] shrink-0 rounded-full transition-transform hover:scale-[1.02] focus:outline-none focus-visible:ring-4 focus-visible:ring-amber-400"
    >
      {/* 15.8% = 38/240: keeps the image inside the banner ring at any size */}
      <img
        src={imgSrc(food.imageUrl)}
        alt={food.name}
        className="absolute inset-[15.8%] h-[68.4%] w-[68.4%] rounded-full object-cover shadow-lg"
      />
      <svg viewBox="0 0 240 240" className="absolute inset-0 h-full w-full animate-spin-slow group-hover:paused">
        <defs>
          {/* full circle as a path starting at the left point, drawn clockwise */}
          <path id={pathId} d={`M ${120 - r},120 a ${r},${r} 0 1,1 ${2 * r},0 a ${r},${r} 0 1,1 ${-2 * r},0`} />
        </defs>
        <use
          href={`#${pathId}`}
          fill="none"
          stroke="#d97706"
          strokeWidth="26"
          strokeLinecap="round"
          strokeDasharray={`${arc} ${circumference}`}
        />
        <text fill="white" fontSize="13" fontWeight="600" dominantBaseline="central">
          <textPath href={`#${pathId}`} startOffset="10">
            {food.name} • {food.shortDesc}
          </textPath>
        </text>
      </svg>
    </button>
  );
}

function FoodModal({ food, onClose }) {
  const [tab, setTab] = useState("ingredients");

  useEffect(() => {
    const onKey = (e) => e.key === "Escape" && onClose();
    window.addEventListener("keydown", onKey);
    return () => window.removeEventListener("keydown", onKey);
  }, [onClose]);

  const tabClass = (t) =>
    `flex-1 border-b-2 py-3 font-semibold ${
      tab === t ? "border-amber-600 text-amber-700" : "border-transparent text-stone-500 hover:text-stone-700"
    }`;

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/60 p-4" onClick={onClose}>
      <div
        role="dialog"
        aria-modal="true"
        aria-label={food.name}
        onClick={(e) => e.stopPropagation()}
        className="flex max-h-[90vh] w-full max-w-lg flex-col overflow-hidden rounded-2xl bg-white shadow-2xl"
      >
        <div className="relative h-56 shrink-0">
          <img src={imgSrc(food.imageUrl)} alt={food.name} className="h-full w-full object-cover" />
          <div className="absolute inset-0 bg-gradient-to-t from-black/70 to-transparent" />
          <h2 className="absolute bottom-4 left-5 text-2xl font-bold text-white">{food.name}</h2>
          <button
            onClick={onClose}
            aria-label="Đóng"
            className="absolute right-3 top-3 h-9 w-9 rounded-full bg-black/50 text-white hover:bg-black/70"
          >
            ✕
          </button>
        </div>

        <div className="flex shrink-0 border-b border-stone-200" role="tablist">
          <button role="tab" aria-selected={tab === "ingredients"} className={tabClass("ingredients")} onClick={() => setTab("ingredients")}>
            Nguyên liệu
          </button>
          <button role="tab" aria-selected={tab === "recipe"} className={tabClass("recipe")} onClick={() => setTab("recipe")}>
            Công thức
          </button>
        </div>

        <div role="tabpanel" className="min-h-0 flex-1 overflow-y-auto p-5">
          {tab === "ingredients" ? (
            <ul className="grid gap-2 sm:grid-cols-2">
              {food.ingredients.map((ing, i) => (
                <li key={i} className="flex items-center gap-2 rounded-lg bg-amber-50 px-3 py-2">
                  <span className="h-2 w-2 shrink-0 rounded-full bg-amber-500" />
                  {ing}
                </li>
              ))}
            </ul>
          ) : (
            <ol className="space-y-3">
              {food.recipeSteps.map((step, i) => (
                <li key={i} className="flex gap-3">
                  <span className="flex h-7 w-7 shrink-0 items-center justify-center rounded-full bg-amber-600 text-sm font-bold text-white">
                    {i + 1}
                  </span>
                  <p className="pt-0.5">{step}</p>
                </li>
              ))}
            </ol>
          )}
        </div>
      </div>
    </div>
  );
}
