import "./globals.css";

export const metadata = { title: "Food App" };

export default function RootLayout({ children }) {
  return (
    <html lang="vi">
      <body className="bg-amber-50 text-stone-800">{children}</body>
    </html>
  );
}
