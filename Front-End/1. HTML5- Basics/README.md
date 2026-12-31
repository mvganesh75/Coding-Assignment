# 1. HTML5 - Basics

## Files Created
- [`basics.html`](basics.html): Complete self-contained HTML5 page demonstrating all required tags (`html`, `head`, `title`, `body`, headings, `p`, `i`, `b`, `a`, `ul`, `li`, `label`, `blockquote`, `hr`, `img`, `div`, `span`), internal page navigation (`#intro`, `#tags`, `#media`, `#pseudo`, `#top`), and CSS pseudo-classes (`:hover`, `:focus`, `:first-child`, `:nth-child`) and pseudo-elements (`::before`, `::after`, `::first-line`, `::selection`).

---

## Good to Know Questions

### 1. Difference between HTML, HTML5, CSS, and JavaScript
| Technology | Role | Key Characteristics |
| :--- | :--- | :--- |
| **HTML** (HyperText Markup Language) | Structure & Content | Defines the skeleton of a web page (headings, paragraphs, links, lists, tables). |
| **HTML5** | Modern Structure & Multimedia | Latest major HTML standard introducing semantic tags (`<header>`, `<article>`, `<section>`, `<footer>`), native `<audio>`/`<video>`, `<canvas>`, new form input types (`date`, `email`, `range`), and APIs (localStorage, geolocation). |
| **CSS** (Cascading Style Sheets) | Presentation & Layout | Controls visual styling: colors, fonts, spacing, borders, Grid/Flexbox layouts, animations, and responsive media queries. |
| **JavaScript** | Behavior & Interactivity | Programming language of the web that handles dynamic logic, DOM manipulation, event handling, form validation, and asynchronous API calls. |

### 2. Difference between `<span>` and `<div>`
- **`<div>` (Division)**: A **block-level** non-semantic container. It starts on a new line and stretches to occupy the full available width of its parent container. Used to group larger sections or layout blocks.
- **`<span>`**: An **inline** non-semantic container. It does not start on a new line and only takes up as much width as its content requires. Used to style or target a small piece of text or inline content within a block element.
