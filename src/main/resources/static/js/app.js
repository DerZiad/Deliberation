/* App shell behaviour: active navigation, mobile sidebar, password toggles. */
(function () {
  'use strict';

  function markActiveLink() {
    var path = window.location.pathname.replace(/\/+$/, '') || '/';
    var best = null;
    var bestLength = -1;
    document.querySelectorAll('.sidebar a.nav-link-item[href]').forEach(function (link) {
      var href = link.getAttribute('href').replace(/\/+$/, '') || '/';
      var matches = path === href || (href !== '/' && path.indexOf(href + '/') === 0);
      if (matches && href.length > bestLength) {
        best = link;
        bestLength = href.length;
      }
    });
    var links = document.querySelectorAll('.sidebar a.nav-link-item[href]');
    var segments = path.split('/').filter(Boolean);
    if (!best || (bestLength <= ('/' + segments[0]).length && segments.length > 1)) {
      // only the space root matched: fall back to the link sharing the most leading path segments: fall back to the link sharing the longest leading path segments
      var bestScore = 1;
      links.forEach(function (link) {
        var parts = link.getAttribute('href').split('/').filter(Boolean);
        var score = 0;
        while (score < parts.length && score < segments.length && parts[score] === segments[score]) score++;
        if (score > bestScore) { best = link; bestScore = score; }
      });
    }
    if (!best) return;
    best.classList.add('is-active');
    best.setAttribute('aria-current', 'page');
    var group = best.closest('details.nav-group');
    if (group) group.open = true;
    var title = document.querySelector('[data-section-title]');
    if (title) {
      title.textContent = group
        ? group.querySelector('summary span').textContent
        : best.textContent.trim();
    }
  }

  function sidebarToggle() {
    document.querySelectorAll('[data-toggle-nav]').forEach(function (button) {
      button.addEventListener('click', function () {
        var open = document.body.classList.toggle('nav-open');
        button.setAttribute('aria-expanded', open ? 'true' : 'false');
      });
    });
    var overlay = document.querySelector('.overlay');
    if (overlay) overlay.addEventListener('click', function () { document.body.classList.remove('nav-open'); });
  }

  function closeMenusOnOutsideClick() {
    document.addEventListener('click', function (event) {
      document.querySelectorAll('details.user-menu[open]').forEach(function (menu) {
        if (!menu.contains(event.target)) menu.open = false;
      });
    });
  }

  function passwordToggles() {
    document.querySelectorAll('[data-toggle-password]').forEach(function (button) {
      button.addEventListener('click', function () {
        var input = document.getElementById(button.getAttribute('data-toggle-password'));
        var show = input.type === 'password';
        input.type = show ? 'text' : 'password';
        button.setAttribute('aria-label', show ? 'Hide password' : 'Show password');
        button.querySelector('.fa').className = 'fa ' + (show ? 'fa-eye-slash' : 'fa-eye');
      });
    });
  }

  function confirmDestructiveLinks() {
    document.querySelectorAll('a[href*="/delete"]').forEach(function (link) {
      link.addEventListener('click', function (event) {
        if (!window.confirm('Delete this item? This cannot be undone.')) event.preventDefault();
      });
    });
  }

  document.addEventListener('DOMContentLoaded', function () {
    markActiveLink();
    sidebarToggle();
    closeMenusOnOutsideClick();
    passwordToggles();
    confirmDestructiveLinks();
  });
})();
