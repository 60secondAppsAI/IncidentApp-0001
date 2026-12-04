import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Incidents from '../components/Incidents.vue';
import IncidentDetail from '../components/IncidentDetail.vue';
import IncidentEvents from '../components/IncidentEvents.vue';
import IncidentEventDetail from '../components/IncidentEventDetail.vue';
import IncidentAssignments from '../components/IncidentAssignments.vue';
import IncidentAssignmentDetail from '../components/IncidentAssignmentDetail.vue';
import IncidentResolutions from '../components/IncidentResolutions.vue';
import IncidentResolutionDetail from '../components/IncidentResolutionDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/incidents',
    name: 'Incidents',
    component: Incidents
  },
  {
    path: '/incident/:id',
    name: 'IncidentDetail',
    component: IncidentDetail,
    props: true
  },
  {
    path: '/incidentEvents',
    name: 'IncidentEvents',
    component: IncidentEvents
  },
  {
    path: '/incidentEvent/:id',
    name: 'IncidentEventDetail',
    component: IncidentEventDetail,
    props: true
  },
  {
    path: '/incidentAssignments',
    name: 'IncidentAssignments',
    component: IncidentAssignments
  },
  {
    path: '/incidentAssignment/:id',
    name: 'IncidentAssignmentDetail',
    component: IncidentAssignmentDetail,
    props: true
  },
  {
    path: '/incidentResolutions',
    name: 'IncidentResolutions',
    component: IncidentResolutions
  },
  {
    path: '/incidentResolution/:id',
    name: 'IncidentResolutionDetail',
    component: IncidentResolutionDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
