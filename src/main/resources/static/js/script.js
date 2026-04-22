// ============================================================
// 1. MOTIVATION BUTTON
// ============================================================

const motivations = [
    '"The secret of getting ahead is getting started." — Mark Twain',
    '"Strive for progress, not perfection."',
    '"Education is the most powerful weapon you can use to change the world." — Nelson Mandela',
    '"Hard work beats talent when talent doesn\'t work hard."',
    '"Success is the sum of small efforts, repeated day in and day out."',
    '"Dream big. Work hard. Stay focused."',
    '"Your future is created by what you do today, not tomorrow."',
    '"Believe in yourself and all that you are. You are capable of more than you know."',
];

let lastMotivationIndex = -1;

function showMotivation() {
    const text = document.getElementById('motivationText');

    // Pick a different quote from the last one shown
    let index;
    do {
        index = Math.floor(Math.random() * motivations.length);
    } while (index === lastMotivationIndex);
    lastMotivationIndex = index;

    // Fade out → change text → fade in
    text.style.opacity = '0';
    setTimeout(() => {
        text.textContent = motivations[index];
        text.style.opacity = '1';
    }, 250);
}

// ============================================================
// 2. SCROLL REVEAL — sections animate in on scroll
// ============================================================

const sections = document.querySelectorAll('.section');

const revealObserver = new IntersectionObserver((entries) => {
    entries.forEach(entry => {
        if (entry.isIntersecting) {
            entry.target.style.opacity    = '1';
            entry.target.style.transform  = 'translateY(0)';
            revealObserver.unobserve(entry.target);
        }
    });
}, { threshold: 0.12 });

sections.forEach(section => {
    section.style.opacity    = '0';
    section.style.transform  = 'translateY(30px)';
    section.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
    revealObserver.observe(section);
});

// ============================================================
// 3. TABLE ROW HIGHLIGHT
// ============================================================

const tableRows = document.querySelectorAll('.table-row');

tableRows.forEach(row => {
    row.addEventListener('mouseenter', () => {
        row.style.cursor = 'default';
    });
});

// ============================================================
// 4. ACHIEVEMENT ITEM CLICK — show small toast
// ============================================================

const achievementItems = document.querySelectorAll('.achievement-item');

achievementItems.forEach(item => {
    item.addEventListener('click', () => {
        const title = item.querySelector('.ach-title').textContent;
        showToast('🏅 ' + title);
    });
    item.style.cursor = 'pointer';
});

function showToast(message) {
    // Remove existing toast if any
    const existing = document.getElementById('toast');
    if (existing) existing.remove();

    const toast = document.createElement('div');
    toast.id = 'toast';
    toast.textContent = message;
    toast.style.cssText = `
        position: fixed;
        bottom: 32px;
        left: 50%;
        transform: translateX(-50%) translateY(20px);
        background: var(--bg-card);
        color: var(--text-primary);
        border: 1px solid var(--accent);
        padding: 12px 24px;
        border-radius: 100px;
        font-family: 'DM Sans', sans-serif;
        font-size: 0.9rem;
        box-shadow: 0 8px 32px rgba(0,0,0,0.3);
        z-index: 999;
        opacity: 0;
        transition: opacity 0.3s ease, transform 0.3s ease;
        white-space: nowrap;
    `;
    document.body.appendChild(toast);

    // Animate in
    requestAnimationFrame(() => {
        requestAnimationFrame(() => {
            toast.style.opacity   = '1';
            toast.style.transform = 'translateX(-50%) translateY(0)';
        });
    });

    // Auto dismiss
    setTimeout(() => {
        toast.style.opacity   = '0';
        toast.style.transform = 'translateX(-50%) translateY(20px)';
        setTimeout(() => toast.remove(), 300);
    }, 2800);
}

// ============================================================
// 5. GPA BAR — animate on load
// ============================================================

// The CSS animation handles the bar on load.
// This ensures the bar re-animates if revisited via smooth scroll.
document.addEventListener('DOMContentLoaded', () => {
    const fill = document.querySelector('.gpa-bar-fill');
    if (fill) {
        fill.style.animation = 'none';
        void fill.offsetWidth; // Force reflow
        fill.style.animation = '';
    }
});

// ============================================================
// 6. CONSOLE GREETING
// ============================================================

console.log('%c👋 Hello from Student Profile!', 'color: #f0c040; font-size: 1.2rem; font-weight: bold;');
console.log('%cBuilt with Spring Boot + Thymeleaf', 'color: #7c6af7; font-size: 0.9rem;');
