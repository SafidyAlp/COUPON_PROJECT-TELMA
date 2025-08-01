// pre load

document.addEventListener('DOMContentLoaded', function() {
	var main = document.getElementById('main');
	var loadingProgress = document.getElementById('loading-progress');

	loadingProgress.style.display = 'block';

	var progressWidth = 0;
	var loadingInterval = setInterval(function() {
		progressWidth += 1;
		loadingProgress.querySelector('.progress-bar').style.width = progressWidth + '%';

		if (progressWidth >= 100) {
			clearInterval(loadingInterval);
			document.body.style.cursor = 'auto';
			loadingProgress.classList.add('d-none');
			main.style.display = 'block';
			$(document).ready(function() {
				var table = $('#listCoupon').DataTable({
					"lengthMenu": [9,20, 50],
					"pageLength": 9,
					"info": false,
					"lengthChange": false
				});
				$('#searchInput').on('input', function() {
					table.search($(this).val()).draw();
				});
				$('#searchForm').on('submit', function(e) {
					e.preventDefault();
					table.search($('#searchInput').val()).draw();
				});
			});

		}
	}, 10);
});

//confirmation delete

function confirmDelete(couponId) {
	if (confirm('Are you sure you want to delete this coupon?')) {
		window.location.href = '/suppCoupon/' + couponId;
	} else {
	}
}

//details coupon 

document.addEventListener('DOMContentLoaded', function() {
	const viewButtons = document.querySelectorAll('.view-button');

	viewButtons.forEach(button => {
		button.addEventListener('click', function() {
			const couponRow = this.closest('tr');
			const couponDetails = getCouponDetails(couponRow);
			displayCouponDetails(couponDetails);
		});
	});

	function getCouponDetails(row) {
		return {
			coupon: row.querySelector('td:nth-child(1)').innerHTML,
			amount: row.querySelector('td:nth-child(2)').innerHTML,
			date: row.querySelector('td:nth-child(3)').innerHTML,
			sender: row.querySelector('td:nth-child(4)').innerHTML,
			receiver: row.querySelector('td:nth-child(5)').innerHTML,
			agency: row.querySelector('td:nth-child(6)').innerHTML,
			status: row.querySelector('td:nth-child(7)').innerHTML,
			expired: row.querySelector('td:nth-child(8)').innerHTML,
		};
	}


	function displayCouponDetails(details) {
		const modalBody = document.getElementById('couponDetails');
		modalBody.innerHTML = `
          <p><strong>Coupon:</strong> ${details.coupon}</p>
          <p><strong>Amount:</strong> ${details.amount}</p>
          <p><strong>Date:</strong> ${details.date}</p>
          <p><strong>Sender:</strong> ${details.sender}</p>
          <p><strong>Receiver:</strong> ${details.receiver}</p>
          <p><strong>Agency:</strong> ${details.agency}</p>
          <p><strong>Status:</strong> ${details.status}</p>
          <p><strong>Expired:</strong> ${details.expired}</p>
        `;

		$('#couponModal').modal('show');
	}
});

//clique droite

function bloquerClicDroit(e) {
	e.preventDefault();
}
document.addEventListener('contextmenu', bloquerClicDroit);


//aucun activité

function afficherModalApresInactivite() {
	var inactiviteTimer;
	function reinitialiserMinuteur() {
		clearTimeout(inactiviteTimer);
		inactiviteTimer = setTimeout(function() {
			$('#confirmationModal').modal('show');
		}, 10 * 60 * 1000);
	}
	$(document).on('mousemove', function() {
		reinitialiserMinuteur();
	});
	$(document).on('keypress', function() {
		reinitialiserMinuteur();
	});

	reinitialiserMinuteur();
}

$(document).ready(function() {
	afficherModalApresInactivite();
});