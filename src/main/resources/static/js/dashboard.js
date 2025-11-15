document.addEventListener('DOMContentLoaded', function() {
	const canvas = document.getElementById('hoursChart');
	if (!canvas) {
		return;
	}

	const ctx = canvas.getContext('2d');

	// projectLabels / projectHours は Thymeleaf から埋め込まれている前提
	const labels = Array.isArray(projectLabels) ? projectLabels : [];
	const data = Array.isArray(projectHours) ? projectHours : [];

	if (labels.length === 0) {
		// データがない時は簡単なメッセージだけ表示
		ctx.font = '16px system-ui';
		ctx.fillText('対象期間のデータがありません。', 20, 40);
		return;
	}

	// Chart.js で棒グラフ表示
	// （色はデフォルトに任せる）
	new Chart(ctx, {
		type: 'bar',
		data: {
			labels: labels,
			datasets: [{
				label: 'プロジェクト別 工数 (h)',
				data: data
			}]
		},
		options: {
			responsive: true,
			plugins: {
				legend: {
					display: true
				},
				tooltip: {
					callbacks: {
						label: function(context) {
							const v = context.parsed.y;
							return ` ${v} 時間`;
						}
					}
				}
			},
			scales: {
				y: {
					beginAtZero: true,
					title: {
						display: true,
						text: '工数 (時間)'
					}
				},
				x: {
					title: {
						display: true,
						text: 'プロジェクト'
					}
				}
			}
		}
	});
});
