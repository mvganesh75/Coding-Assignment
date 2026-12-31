# 3. HTML5 - Semantic Elements

## Files Created
- [`non-semantic.html`](non-semantic.html): Task 1 — Web page structured with non-semantic `<div>` and `<span>` elements.
- [`semantics-basic.html`](semantics-basic.html): Task 2 — Web page using `<form>`, `<table>`, and `<article>`.
- [`Semantics.html`](Semantics.html): Task 3 — Web page using all listed HTML5 semantic elements: `<article>`, `<aside>`, `<figcaption>`, `<figure>`, `<footer>`, `<header>`, `<hgroup>`, `<mark>`, `<nav>`, `<section>`, and `<time>`.

---

## Good to Know Questions

### 1. Difference between `<span>` and `<div>`
- **`<div>`**: Block-level generic container; starts on a new line and takes full available width.
- **`<span>`**: Inline generic container; stays on the same line and takes only the width of its content.

### 2. Difference between HTML4 and HTML5 for Header, Menu, Content, Article, and Footer
In **HTML4**, developers had to rely on generic `<div>` elements with `id` or `class` attributes, whereas **HTML5** introduced dedicated semantic elements:

| Concept | HTML4 Approach | HTML5 Semantic Tag | Benefit |
| :--- | :--- | :--- | :--- |
| **Header** | `<div id="header">` | `<header>` | Native landmark for introductory content/logo. |
| **Menu / Navigation** | `<div id="menu">` or `<div class="nav">` | `<nav>` | Identifies primary navigation links for screen readers. |
| **Content / Section** | `<div id="content">` | `<main>` / `<section>` | Clearly marks main body and thematic content groups. |
| **Article** | `<div class="article">` / `<div class="post">` | `<article>` | Marks self-contained, syndicatable content. |
| **Footer** | `<div id="footer">` | `<footer>` | Native landmark for copyright, author, and bottom links. |
