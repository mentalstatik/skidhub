# Frost 2.0.184 — Public Configs refresh

Public Configs now uses the selected custom GUI font for headings, metadata, buttons and editable fields. Search and config-name fields use matching custom-font cursor, selection and mouse-position measurements while retaining native text editing and clipboard shortcuts.

The menu has a dark layered surface, quieter borders, consistent card spacing, category descriptions, a sliding active tab, eased hover feedback, staggered card entrances, smooth scrolling, animated dialogs and a loading state. Rendering scales to smaller windows; pointer coordinates use the same scale. Cards retain their positions when only counts refresh. Rendering uses existing rounded-rectangle drawing and bounded text caches rather than adding another blur pass.

Player usernames are no longer displayed or read into cards. Cards say **Community config** or **Your config**. New posts send the generic author label **Community** instead of the Minecraft account name. Previously stored author metadata is not changed on the server; it is hidden in this menu. Titles chosen by publishers remain as entered.

Existing cloud configs, ownership, likes, imports and backups continue using the same service. No server migration is required. Draft config names are preserved when the window is resized.

Validation: Java compilation and the existing build checks. The redesigned menu has not been manually exercised inside Minecraft in this session.
