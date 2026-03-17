import React from 'react';
import './GroupDashboard.css';
import Sidebar from '../components/Sidebar';
import GroupExpensesList from '../components/GroupExpensesList';
import GroupBalances from '../components/GroupBalances';

const mockGroup = {
  name: 'Expenses',
  totalBalance: 3420.5,
  youAreOwed: 1280.0,
  youOwe: 450.25,
  expenses: [
    {
      id: 1,
      title: 'Dinner at Nobu',
      category: 'Food & Drink',
      location: 'Malibu, CA',
      date: 'Yesterday',
      total: 245.0,
      status: 'You lent $122.50',
      statusType: 'positive',
      icon: '🍽️',
      participants: [
        'https://lh3.googleusercontent.com/aida-public/AB6AXuA6bfXl-D345tcrw0SVI3G8WVOZ2ciQsfIidRJ6amqmclvOOmQQOA6X8c8XUVNLcf8_taXv6tLiaJye6O8-UuTzW6EVo88Xq4kq51VU8xlB_2w0ATf947X6bk1i9zp7UBkyY0Q2g41bpUwgWuCtDbZNh1DVWZ0Dt2GcFONF5-ds-IYWxiOwVnZoxO58PQ6KCoOdS_w4uWB4Tw65FyGNgQnfFOY_d19lAfLJVNo7eulOQ9P_bG23kTiYn4vdRZO9oCbZgVkAniUJcw',
        'https://lh3.googleusercontent.com/aida-public/AB6AXuA8LrkbWxbDfh16OpTihIwzhK7VWUC_YYP6-JY9BAeiL1N75VWTJSop_5NS0ghZiJjGA0sCuNp_WGxxdNqpmZVkWlWoh_NnxPe6GwlN4kI1oUNHQKHEqAc9is3Zrhw_4pMALPEZhYQfQVeEgJUHV_PK3fmJuDbZLModItbK2_f4_C4iyOnTOtyaCsgc7BamTRkAhd7ZU_BAasxWNJKktqpOgKXSVTX0hin8CHYWEg10ibDvjVP4Lbz0_-nkA-lwv7ZFgQWdJ2tihw',
      ],
    },
    {
      id: 2,
      title: 'Electricity Bill',
      category: 'Utilities',
      location: 'Home',
      date: 'Yesterday',
      total: 120.0,
      status: 'You owe $40.00',
      statusType: 'negative',
      icon: '⚡',
      participants: [
        'https://lh3.googleusercontent.com/aida-public/AB6AXuBZlxWvRrR1JkEEpza0heWvYFIHRZLXRkxOkeHEpedukZpDFHC8rwI_E7C4NMQUKHr-YvEIuJT_uIDDOTjkeSfHgikeBHXKvEoU_l9CQ4pa1JTKcOlllMPI2V-OcxfzNHvI2AH8Wug5CD6G18OCWAK0byMbhdUzB_Ymp0eZWUsTK_97wDGC-JsEdRc-yN3fLbGo9p4idhJdwhDGhUSN-VHh5VzsN2-caMpnMmVCQcbRi6YhVnMKxHo3SlzXikKWWd65sGD01bw6pA',
      ],
    },
    {
      id: 3,
      title: 'Netflix Subscription',
      category: 'Entertainment',
      location: 'Recurring',
      date: 'Oct 24, 2023',
      total: 15.99,
      status: 'Settled',
      statusType: 'neutral',
      icon: '🎬',
      participants: [
        'https://lh3.googleusercontent.com/aida-public/AB6AXuD1wC4NqYhq-8spVe1fNTZ38ab0pqieTEQ5OIOQH26vPAJItqmPA7BUNPJqpReBLMIs0B9-QZx8BA4-B7p_U6GYbcP0RNIHho0zH-c_o21xCkYt943qR48_oYwW7JK3e3VNglsMToJ0A6G9-3eIBEecvT7DfaeVuNuYAfn-7qIQqfp1-aoLi90_fIdGFSyI9B1RZY56uovhr36j1rKYcEy-Odv3coAFnBzBKgkI5AfXhfyfHVPHIz-B0isOkT9eLyIrHdbLWdOeSA',
      ],
    },
  ],
  balances: [
    { name: 'John Doe', amount: 45.0, color: '#10b981', subtitle: 'Shared Apartment' },
    { name: 'Alex Miller', amount: -12.4, color: '#6366f1', subtitle: 'Europe Trip' },
    { name: 'Sarah Taylor', amount: 230.15, color: '#f59e0b', subtitle: 'Lunch Club' },
    { name: 'Ryan Kim', amount: 0, color: '#f43f5e', subtitle: 'Office Coffee' },
  ],
};

export default function GroupDashboard() {
  return (
    <div className="group-dashboard">
      <Sidebar />
      <main className="group-main">
        <header className="group-header">
          <div className="group-header-left">
            <h2>{mockGroup.name}</h2>
            <div className="search-container">
              <input className="group-search" placeholder="Search transactions, groups..." />
            </div>
          </div>
          <div className="group-header-right">
            <button className="group-add-btn">+ Add Expense</button>
            <div className="user-avatar">
              <img src="https://lh3.googleusercontent.com/aida-public/AB6AXuAkRssNDpA5Daie-w6t4c8u-pSK6uCX6lqc9c3YRMe3xLev1F32atw609uRaK3MiVKvJ5Lmxm3Upp9uNkfky5MHYw3VHgEUuXRb0Fo2NMBbdqHPYJBaRzVK8vR0PZ2C-K1T9xBy7gtFHg0qcal9O8IvxzNH49mHcT2QFd5e0MQ2ZSly4pWcxQFkce2t10KercFcs07GJrPbj2ItxQblr6C6jsGpIbCebAXUM6Bym_wN5txl_Xu0R2-GR5w-Qa3YOLsauwA5LE0kjA" alt="User" />
            </div>
          </div>
        </header>
        <div className="group-content">
          <GroupExpensesList expenses={mockGroup.expenses} />
        </div>
      </main>
      <aside className="group-aside">
        <GroupBalances balances={mockGroup.balances} />
      </aside>
    </div>
  );
}
