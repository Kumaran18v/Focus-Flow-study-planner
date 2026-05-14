# Design System: Atmospheric Intelligence

## 1. Overview & Creative North Star
The Creative North Star for this design system is **"The Focused Sanctuary."** 

Unlike traditional productivity tools that feel like rigid spreadsheets, this system is designed to feel like a premium, quiet workspace. It breaks the "template" look by favoring **tonal depth over structural lines** and **intentional asymmetry over rigid grids**. By utilizing overlapping glass surfaces and high-contrast typography scales, we move away from a standard utility app toward an editorial, immersive experience. The goal is to reduce cognitive load through a UI that feels like it’s breathing, using "FocusFlow" logic to guide the eye through soft gradients and deep, obsidian-like layers.

---

## 2. Colors
Our palette is rooted in the depth of a midnight sky, utilizing rich purples and teals to create a sense of calm and "flow."

### Color Roles
- **Primary (`#bdc2ff`):** Used for high-emphasis states and active focus indicators.
- **Secondary (`#ddb8ff`):** Soft accents that provide a "glow" effect without distracting from the primary task.
- **Tertiary (`#3cddc7`):** Reserved for "Flow State" achievements or successful completion markers.
- **Surface Tiers:** We use `surface_container_lowest` (#060e20) through `surface_container_highest` (#2d3449) to build a sense of physical proximity to the user.

### The "No-Line" Rule
**Explicit Instruction:** Designers are prohibited from using 1px solid borders to section content. Boundaries must be defined solely through background color shifts. For example, a card (`surface_container_high`) sits on a section (`surface_container_low`) to create a boundary through value alone.

### Surface Hierarchy & Nesting
Treat the UI as a series of stacked, frosted glass sheets. 
- **The Base:** Use `background` (#0b1326).
- **The Nested Layer:** Use `surface_container_low` for secondary content areas.
- **The Interactive Layer:** Use `surface_container_high` for primary interactive cards.

### The "Glass & Gradient" Rule
To achieve a premium feel, hero elements (like the timer display) should utilize **Glassmorphism**. Combine a semi-transparent `surface_variant` with a `backdrop-blur` (16px–32px). 
**Signature Texture:** Use a linear gradient from `primary` (#bdc2ff) to `primary_container` (#7c87f3) at a 135-degree angle for main Action Buttons to provide "soul" and a tactile, glowing quality.

---

## 3. Typography
We use an editorial hierarchy that pairs the structural strength of **Manrope** with the functional clarity of **Inter**.

- **Display & Headline (Manrope):** Large, bold weights (`display-lg` to `headline-sm`). These are the anchors of the screen, used for timer digits and daily goals. The high-contrast scale between a `display-lg` (3.5rem) and `body-md` (0.875rem) creates an "Executive" look.
- **Title & Body (Manrope):** Medium weights for titles to maintain brand personality, with Light or Regular weights for body text to ensure maximum legibility against dark backgrounds.
- **Labels (Inter):** Small, precise, and utilitarian. Used for micro-copy and secondary metadata to differentiate from the "brand" voice of Manrope.

---

## 4. Elevation & Depth
Depth in this system is an atmospheric effect, not a structural one.

- **The Layering Principle:** Achieve lift by stacking surface tiers. A `surface_container_highest` card on a `surface` background creates a natural elevation. 
- **Ambient Shadows:** When an element must "float" (e.g., a Bottom Sheet), use a shadow with a blur of 40px and 6% opacity. The shadow color must be a dark navy tint of the background, never a neutral grey, to maintain the "Dark Navy" atmosphere.
- **The "Ghost Border" Fallback:** If a border is required for accessibility, use the `outline_variant` (#464554) at **15% opacity**. Anything higher is too aggressive for this system.
- **Glassmorphism Integration:** Use `surface_tint` (#bdc2ff) at very low opacities (3-5%) as an overlay on glass cards to simulate the way light hits a physical glass edge.

---

## 5. Components

### Buttons
- **Primary:** Gradient-filled (`primary` to `primary_container`) with `xl` (1.5rem) rounded corners. No border.
- **Secondary:** Glass-style. Semi-transparent `surface_container_highest` with a `backdrop-blur`.
- **Tertiary:** Pure text using `primary` color, reserved for low-emphasis "Cancel" or "Edit" actions.

### Cards & Lists
- **Rule:** Absolute prohibition of divider lines. Separate list items using `sm` (0.25rem) vertical spacing or by nesting items within a `surface_container_low` track.
- **Cards:** Use `xl` roundedness. Content inside should have ample breathing room (24px padding).

### Input Fields
- **Styling:** Use `surface_container_highest` as the background. No bottom line. Use a `sm` (0.25rem) roundedness to keep them distinct from the more aggressive `xl` curves of the main UI cards.
- **Active State:** Instead of a thick border, use a subtle "glow" by applying a 1px `Ghost Border` at 40% opacity using the `primary` color.

### Context-Specific: The "Flow Timer"
- A large, circular glass container using `surface_variant` with a 20% opacity. 
- The progress ring should be a gradient of `primary` to `tertiary`.

---

## 6. Do's and Don'ts

### Do
- **Do** use asymmetrical layouts for dashboard summaries to feel "bespoke."
- **Do** use `tertiary` (#3cddc7) sparingly as a "reward" color for focus streaks.
- **Do** prioritize negative space. If a screen feels crowded, remove a container, don't shrink the text.

### Don't
- **Don't** use pure black (#000000). Always use the `background` (#0b1326) to maintain tonal richness.
- **Don't** use "Drop Shadows" on flat buttons; let the color and gradient define the interactivity.
- **Don't** use standard 8px or 16px "Material" grids religiously. Allow elements to overlap slightly (e.g., a floating chip over a card edge) to break the grid's rigidity.