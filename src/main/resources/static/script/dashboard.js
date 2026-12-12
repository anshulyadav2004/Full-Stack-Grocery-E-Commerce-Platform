
function toggleAdminMenu() {
    document.getElementById('mobileAdminMenu').classList.toggle('hidden');
}

function switchAdminTab(tabName) {
    document.querySelectorAll('.admin-section').forEach(sec => sec.classList.add('hidden'));
    const target = document.getElementById('section-' + tabName);
    if (target) target.classList.remove('hidden');

    document.querySelectorAll('.admin-tab-btn').forEach(btn => {
        btn.className = 'admin-tab-btn px-3.5 py-1.5 text-xs font-semibold rounded-lg text-slate-600 hover:text-slate-900 transition';
    });
    const activeBtn = document.getElementById('tab-btn-' + tabName);
    if (activeBtn) {
        activeBtn.className = 'admin-tab-btn px-3.5 py-1.5 text-xs font-bold rounded-lg bg-white text-brand-800 shadow-sm transition';
    }

    const mobileMenu = document.getElementById('mobileAdminMenu');
    if (mobileMenu) mobileMenu.classList.add('hidden');

    if (tabName === 'analytics') initAnalyticsChart();
}



