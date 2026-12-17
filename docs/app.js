(() => {
  const ACCENT_PALETTE = [
    { name: "cobalt", hex: "#0050EF" },
    { name: "lime", hex: "#A4C400" },
    { name: "green", hex: "#60A917" },
    { name: "emerald", hex: "#008A00" },
    { name: "teal", hex: "#00ABA9" },
    { name: "cyan", hex: "#1BA1E2" },
    { name: "indigo", hex: "#6A00FF" },
    { name: "violet", hex: "#AA00FF" },
    { name: "pink", hex: "#EA3B8D" },
    { name: "crimson", hex: "#A20025" },
    { name: "red", hex: "#E51400" },
    { name: "orange", hex: "#FA6800" },
    { name: "amber", hex: "#F0A30A" },
    { name: "yellow", hex: "#E3C800" },
    { name: "brown", hex: "#825A2C" },
    { name: "olive", hex: "#6D8764" },
    { name: "steel", hex: "#647687" },
    { name: "mauve", hex: "#76608A" },
    { name: "magenta", hex: "#E864CD" },
    { name: "taupe", hex: "#87794E" },
  ];

  const tabs = Array.from(document.querySelectorAll('.pivot-tab[role="tab"]'));
  const panels = Array.from(document.querySelectorAll('.pivot-panel[role="tabpanel"]'));
  const appBarCircles = Array.from(document.querySelectorAll(".appbar-circle[data-switch-tab]"));

  function selectTab(tab, focusTab = false) {
    if (!tab) return;
    const panelId = tab.dataset.panel;

    for (const item of tabs) {
      const active = item === tab;
      item.setAttribute("aria-selected", String(active));
      item.toggleAttribute("focusgroupstart", active);
      item.tabIndex = active ? 0 : -1;
    }

    for (const panel of panels) {
      const active = panel.id === panelId;
      if (active) {
        panel.removeAttribute("hidden");
        panel.tabIndex = 0;
        panel.classList.remove("is-entering");
        void panel.offsetWidth;
        panel.classList.add("is-entering");
      } else {
        panel.hidden = "until-found";
        panel.removeAttribute("tabindex");
        panel.classList.remove("is-entering");
      }
    }

    for (const circle of appBarCircles) {
      circle.classList.toggle("is-active", circle.dataset.switchTab === tab.id);
    }

    tab.scrollIntoView({ block: "nearest", inline: "nearest", container: "nearest" });
    if (focusTab) tab.focus();
    window.scrollTo({ top: 0, behavior: "instant" });
  }

  for (const tab of tabs) {
    tab.addEventListener("click", () => selectTab(tab, false));
    tab.addEventListener("keydown", (event) => {
      const idx = tabs.indexOf(tab);
      let nextIdx = -1;
      if (event.key === "ArrowRight") nextIdx = (idx + 1) % tabs.length;
      else if (event.key === "ArrowLeft") nextIdx = (idx - 1 + tabs.length) % tabs.length;
      else if (event.key === "Home") nextIdx = 0;
      else if (event.key === "End") nextIdx = tabs.length - 1;
      if (nextIdx >= 0) {
        event.preventDefault();
        selectTab(tabs[nextIdx], true);
      }
    });
  }

  for (const panel of panels) {
    panel.addEventListener("beforematch", () => {
      const ownerTab = document.getElementById(panel.getAttribute("aria-labelledby"));
      if (ownerTab) selectTab(ownerTab, false);
    });
  }

  for (const trigger of document.querySelectorAll("[data-switch-tab]")) {
    trigger.addEventListener("click", () => {
      const targetTab = document.getElementById(trigger.dataset.switchTab);
      if (targetTab) {
        selectTab(targetTab, false);
        const drawer = document.getElementById("appbar-drawer");
        const moreBtn = document.getElementById("appbar-more-btn");
        if (drawer && !drawer.hasAttribute("hidden")) {
          drawer.hidden = true;
          if (moreBtn) moreBtn.setAttribute("aria-expanded", "false");
        }
      }
    });
  }

  // Accent grid (matches settings/onboarding 20-tile chooser)
  const accentGrid = document.getElementById("accent-grid");
  const colorNameEl = document.getElementById("active-color-name");
  let selectedHex = "#EA3B8D";

  function applyAccent(name, hex) {
    selectedHex = hex;
    document.documentElement.style.setProperty("--accent", hex);
    if (colorNameEl) colorNameEl.textContent = name;
    if (!accentGrid) return;
    for (const btn of accentGrid.querySelectorAll(".accent-swatch")) {
      const active = btn.dataset.hex === hex;
      btn.setAttribute("aria-checked", String(active));
      btn.textContent = active ? "✓" : "";
    }
  }

  if (accentGrid) {
    for (const swatch of ACCENT_PALETTE) {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "accent-swatch metro-tilt";
      btn.setAttribute("role", "radio");
      btn.setAttribute("aria-label", swatch.name);
      btn.dataset.hex = swatch.hex;
      btn.style.setProperty("--swatch-color", swatch.hex);
      btn.addEventListener("click", () => applyAccent(swatch.name, swatch.hex));
      accentGrid.appendChild(btn);
    }
    applyAccent("pink", selectedHex);
  }

  // Animation speed segmented preview
  const speedMap = { slow: "620ms", normal: "360ms", fast: "190ms" };
  const speedButtons = Array.from(document.querySelectorAll(".seg-btn[data-speed]"));
  for (const btn of speedButtons) {
    btn.addEventListener("click", () => {
      const mode = btn.dataset.speed;
      document.documentElement.style.setProperty("--duration-turn", speedMap[mode] || "360ms");
      for (const sibling of speedButtons) {
        sibling.classList.toggle("active", sibling === btn);
      }
      const activePanel = panels.find((p) => !p.hasAttribute("hidden"));
      if (activePanel) {
        activePanel.classList.remove("is-entering");
        void activePanel.offsetWidth;
        activePanel.classList.add("is-entering");
      }
    });
  }

  // App bar drawer toggle
  const moreBtn = document.getElementById("appbar-more-btn");
  const drawer = document.getElementById("appbar-drawer");
  if (moreBtn && drawer) {
    moreBtn.addEventListener("click", () => {
      const open = drawer.hasAttribute("hidden");
      drawer.hidden = !open;
      moreBtn.setAttribute("aria-expanded", String(open));
    });
  }

  // Native <dialog> lightbox with Safari light-dismiss fallback (Modern Web Guidance)
  const dialog = document.getElementById("screen-dialog");
  const dialogTitle = document.getElementById("dialog-title");
  const dialogImg = document.getElementById("dialog-image");
  const dialogCaption = document.getElementById("dialog-caption");

  if (dialog && dialogTitle && dialogImg && dialogCaption) {
    for (const item of document.querySelectorAll("[data-lightbox]")) {
      item.addEventListener("click", () => {
        dialogImg.src = item.dataset.lightbox;
        dialogImg.alt = item.dataset.title || "";
        dialogTitle.textContent = item.dataset.title || "preview";
        dialogCaption.textContent = item.dataset.caption || "";
        dialog.showModal();
      });
    }

    if (!("closedBy" in HTMLDialogElement.prototype)) {
      const isOutside = (event) => {
        const rect = dialog.getBoundingClientRect();
        return (
          event.clientX < rect.left ||
          event.clientX > rect.right ||
          event.clientY < rect.top ||
          event.clientY > rect.bottom
        );
      };
      let pressedOutside = false;
      dialog.addEventListener("pointerdown", (e) => {
        pressedOutside = isOutside(e);
      });
      dialog.addEventListener("pointerup", (e) => {
        if (pressedOutside && isOutside(e)) dialog.close();
      });
    }
  }

  // Continuous walkthrough video playback + reduced motion + accessible pause toggle
  const reducedMotionQuery = window.matchMedia("(prefers-reduced-motion: reduce)");
  const demoVideos = Array.from(document.querySelectorAll(".demo-video"));

  function updateToggleLabel(video) {
    const btn = document.querySelector(`[data-video-toggle="${video.id}"]`);
    if (btn) btn.textContent = video.paused ? "play demo" : "pause demo";
  }

  for (const video of demoVideos) {
    if (reducedMotionQuery.matches) {
      video.removeAttribute("autoplay");
      video.pause();
    } else {
      video.play().catch(() => {});
    }
    video.addEventListener("play", () => updateToggleLabel(video));
    video.addEventListener("pause", () => updateToggleLabel(video));
    updateToggleLabel(video);
  }

  for (const btn of document.querySelectorAll("[data-video-toggle]")) {
    btn.addEventListener("click", () => {
      const targetVideo = document.getElementById(btn.dataset.videoToggle);
      if (!targetVideo) return;
      if (targetVideo.paused) {
        targetVideo.play().catch(() => {});
      } else {
        targetVideo.pause();
      }
    });
  }

  reducedMotionQuery.addEventListener("change", (event) => {
    if (event.matches) {
      for (const video of demoVideos) video.pause();
    }
  });

  // Initialize first tab indicator cleanly
  selectTab(tabs[0], false);
})();
